import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


//This class should extend JFrame and implement the ActionListener Interface
public class BankAccountGUI extends JFrame implements ActionListener {


    final JButton deposit = new JButton("Deposit");
    final JButton withdraw = new JButton("withdraw ");
    //complete the implementation of the different user interface components
    private final JLabel amountLabel = new JLabel("Amount");
    private final JTextField amountField = new JTextField(5);
    //create the three panels topPanel, middlePanel and bottomPanel
    private final JPanel topPanel = new JPanel();
    private final JPanel middlePanel = new JPanel();
    private final JPanel bottompanel = new JPanel();
    /// //////////////////////////////////////////////////////////////////////////////////
    private final JLabel balanceLabel = new JLabel("Starting Balance = ");
    private final BankAccount bankAccount = new BankAccount("100", "Dayo");
    private double amountInput = bankAccount.getBalance();
    // declare a new BankAccount object (myAccount) with account number and name of your choice here


    public BankAccountGUI() {

        JFrame frame = new JFrame();
        frame.setTitle("My Account");
        //set the title for the frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exists the application when frame is closed

        //set the frame size and location
        frame.setSize(300, 200);

        //add the action listeners for your buttons
        amountField.addActionListener(this);   // Enter in the text field -> actionPerformed(e)

        topPanel.add(amountLabel);
        topPanel.add(amountField);
        amountField.addActionListener(this);

        //add the buttons to the middlePanel here
        middlePanel.add(deposit);
        deposit.addActionListener(this);
        middlePanel.add(withdraw);
        withdraw.addActionListener(this);
        //add the balanceLabel to the bottom Panel
        bottompanel.add(balanceLabel);

        frame.add(BorderLayout.NORTH, topPanel);

        // add the middlePanel to the CENTER of the frame here
        frame.add(BorderLayout.CENTER, middlePanel);
        //add the bottomPanel to the bottom of the frame here
        frame.add(BorderLayout.SOUTH, bottompanel);

        // set the fame visibility to true
        frame.setVisible(true);
        balanceLabel.setText("Starting Balance = " + amountInput);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        // e = the event Java creates for you when the user presses Enter or clicks a button.
        // e.getSource() tells you WHICH component caused it.
        if (Double.parseDouble(amountField.getText()) < 0) {
            System.out.println(amountInput + " is Negative");
            JOptionPane.showMessageDialog(null, "Negative number not allowed");
            throw new RuntimeException("negative number not allowed");
        } else {
            try {

                amountInput = Double.parseDouble(amountField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Digits Only");
                return;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "check Input no empty string");
                return;
            }

            System.out.println(bankAccount.getBalance());
            if (e.getSource() == amountField) {

                System.out.println("Enter pressed in the amount field: " + amountField.getText());
            }
            // write code to get text from amountField and convert to double here

            // write event handler for deposit button here
            else if (e.getSource() == deposit) {
                bankAccount.deposit(amountInput);
                balanceLabel.setText("\"Starting Balance = " + bankAccount.getBalance());
            }

            // write event handler for withdraw button here
            else if (e.getSource() == withdraw) {
                if (!bankAccount.withdraw(amountInput)) {
                    JOptionPane.showMessageDialog(null, "you can't withdraw greater than the amount", "Balance Low", JOptionPane.ERROR_MESSAGE);
                }

                balanceLabel.setText("\"Starting Balance = " + (bankAccount.getBalance()));
            }
        }
    }

}
