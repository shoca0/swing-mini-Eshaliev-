import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class mini1 extends JFrame {

    private JLabel hoursDisplay, minutesDisplay, secondsDisplay;
    private JLabel hoursLabel, minutesLabel, secondsLabel;
    private JButton startButton, pauseButton, resetButton;
    private JPanel progressPanel;

    private Timer timer;
    private int elapsedTime = 0;
    private boolean isRunning = false;


    private static final Color COLOR_BG_WINDOW = new Color(5, 10, 15);
    private static final Color COLOR_BG_PANEL = new Color(15, 25, 35, 220);
    private static final Color COLOR_TEXT_MAIN = new Color(220, 240, 255);
    private static final Color COLOR_TEXT_LABELS = new Color(100, 130, 150);

    private static final Color COLOR_NEON_BLUE = new Color(50, 180, 255);
    private static final Color COLOR_NEON_GREEN = new Color(0, 230, 160);
    private static final Color COLOR_NEON_RED = new Color(255, 60, 80);
    private static final Color COLOR_NEON_GRAY = new Color(60, 70, 80);

    private static final Font FONT_DIGITS = new Font("Consolas", Font.BOLD, 42);
    private static final Font FONT_LABELS = new Font("Arial", Font.PLAIN, 10);
    private static final Font FONT_BUTTONS = new Font("Segoe UI", Font.BOLD, 11);

    public mini1() {
        setTitle("FU_T_UR_E Stopwatch (Modul 5)");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_BG_WINDOW);
        setLayout(new GridBagLayout());


        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.dispose();
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setPreferredSize(new Dimension(300, 180));
        mainPanel.setBackground(COLOR_BG_PANEL);
        mainPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("T I M E R");
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        titleLabel.setForeground(COLOR_TEXT_MAIN);
        titleLabel.setBounds(120, 10, 60, 20);
        mainPanel.add(titleLabel);


        int startX = 25;
        int blockWidth = 70;
        int blockHeight = 60;
        int labelOffset = 65;


        hoursDisplay = createDigitDisplay();
        hoursDisplay.setBounds(startX, 45, blockWidth, blockHeight);
        mainPanel.add(hoursDisplay);
        hoursLabel = createLabel("HOURS");
        hoursLabel.setBounds(startX, 45 + labelOffset, blockWidth, 15);
        mainPanel.add(hoursLabel);

        mainPanel.add(createDivider(startX + blockWidth + 5, 65));

        minutesDisplay = createDigitDisplay();
        minutesDisplay.setBounds(startX + blockWidth + 15, 45, blockWidth, blockHeight);
        mainPanel.add(minutesDisplay);
        minutesLabel = createLabel("MINUTES");
        minutesLabel.setBounds(startX + blockWidth + 15, 45 + labelOffset, blockWidth, 15);
        mainPanel.add(minutesLabel);

        mainPanel.add(createDivider(startX + 2 * blockWidth + 20, 65));

        secondsDisplay = createDigitDisplay();
        secondsDisplay.setBounds(startX + 2 * blockWidth + 30, 45, blockWidth, blockHeight);
        mainPanel.add(secondsDisplay);
        secondsLabel = createLabel("SECONDS");
        secondsLabel.setBounds(startX + 2 * blockWidth + 30, 45 + labelOffset, blockWidth, 15);
        mainPanel.add(secondsLabel);


        int btnY = 135;
        int btnWidth = 75;
        int btnHeight = 28;

        startButton = createFuturisticButton("START", COLOR_NEON_GREEN);
        startButton.setBounds(startX, btnY, btnWidth, btnHeight);
        mainPanel.add(startButton);

        pauseButton = createFuturisticButton("PAUSE", COLOR_NEON_GRAY);
        pauseButton.setBounds(startX + btnWidth + 15, btnY, btnWidth, btnHeight);
        pauseButton.setEnabled(false);
        mainPanel.add(pauseButton);

        resetButton = createFuturisticButton("RESET", COLOR_NEON_RED);
        resetButton.setBounds(startX + 2 * btnWidth + 30, btnY, btnWidth, btnHeight);
        mainPanel.add(resetButton);


        progressPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();

                g2d.setColor(new Color(10, 40, 60));
                g2d.fillRoundRect(0, 0, width, height, 5, 5);

                if (isRunning) {
                    float[] dist = {0.0f, 0.5f, 1.0f};
                    Color[] colors = {COLOR_NEON_GREEN, COLOR_NEON_BLUE, COLOR_NEON_RED};
                    LinearGradientPaint p = new LinearGradientPaint(0, 0, width, 0, dist, colors);
                    g2d.setPaint(p);
                    g2d.fillRoundRect(0, 0, (int)(width * 0.7), height, 5, 5);
                }

                g2d.dispose();
            }
        };
        progressPanel.setBounds(10, 172, 280, 4);
        progressPanel.setOpaque(false);
        mainPanel.add(progressPanel);

        add(mainPanel, new GridBagConstraints());

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedTime += 1000;
                updateTimeDisplay();
            }
        });

        setupActions();

        setVisible(true);
    }


    private JLabel createDigitDisplay() {
        JLabel label = new JLabel("00", JLabel.CENTER);
        label.setFont(FONT_DIGITS);
        label.setForeground(COLOR_TEXT_MAIN);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 100, 150), 1),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)
        ));
        return label;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(FONT_LABELS);
        label.setForeground(COLOR_TEXT_LABELS);
        return label;
    }

    private JLabel createDivider(int x, int y) {
        JLabel label = new JLabel(":");
        label.setFont(new Font("Consolas", Font.BOLD, 36));
        label.setForeground(COLOR_TEXT_LABELS);
        label.setBounds(x, y, 10, 30);
        return label;
    }

    private JButton createFuturisticButton(String text, Color baseColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isRollover()) {
                    g2d.setColor(baseColor.brighter());
                } else if (!isEnabled()) {
                    g2d.setColor(new Color(40, 50, 60));
                } else {
                    g2d.setColor(baseColor);
                }

                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                super.paintComponent(g);
                g2d.dispose();
            }
        };
        button.setFont(FONT_BUTTONS);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        return button;
    }

    private void setupActions() {
        startButton.addActionListener(e -> {
            timer.start();
            isRunning = true;
            startButton.setEnabled(false);
            pauseButton.setEnabled(true);
            startButton.setText("RESUME");
            progressPanel.repaint();
        });

        pauseButton.addActionListener(e -> {
            timer.stop();
            isRunning = false;
            startButton.setEnabled(true);
            pauseButton.setEnabled(false);
            progressPanel.repaint();
        });

        resetButton.addActionListener(e -> {
            timer.stop();
            isRunning = false;
            elapsedTime = 0;
            updateTimeDisplay();
            startButton.setEnabled(true);
            pauseButton.setEnabled(false);
            startButton.setText("START");
            progressPanel.repaint();
        });
    }

    private void updateTimeDisplay() {
        int h = elapsedTime / 3600000;
        int m = (elapsedTime / 60000) % 60;
        int s = (elapsedTime / 1000) % 60;

        hoursDisplay.setText(String.format("%02d", h));
        minutesDisplay.setText(String.format("%02d", m));
        secondsDisplay.setText(String.format("%02d", s));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(mini1::new);
    }
}