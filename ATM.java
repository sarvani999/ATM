import java.util.Scanner;
class InsufficientBalance extends RuntimeException {
    public InsufficientBalance(String message) {
        super(message);
    }
}
public class ATM {
    public static void main(String[] args) {
        int correctPin = 1234;
        int balance = 2000;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Insert your ATM card (press Enter to continue)");
        scanner.nextLine();

        System.out.println("Select language: 1. English  2. Telugu");
        int langChoice = scanner.nextInt();
        if (langChoice != 1 && langChoice != 2) {
            System.out.println("Invalid language selection. Exiting...");
            return;
        }

        System.out.println("Select transaction type: 1. Withdraw  2. Deposit  3. Balance Inquiry");
        int txnType = scanner.nextInt();
        if (txnType != 1) {
            System.out.println("Only withdrawal is supported in this demo. Exiting...");
            return;
        }

        System.out.println("Select account type: 1. Savings  2. Current");
        int accType = scanner.nextInt();
        if (accType != 1 && accType != 2) {
            System.out.println("Invalid account type. Exiting...");
            return;
        }

        System.out.println("Enter your 4-digit PIN:");
        int enteredPin = scanner.nextInt();
        if (enteredPin != correctPin) {
            System.out.println("Incorrect PIN. Transaction cancelled.");
            return;
        }

        System.out.println("Enter amount to withdraw:");
        int amount = scanner.nextInt();

        try {
            if (amount % 100 != 0) {
                throw new IllegalArgumentException("Amount must be in multiples of ₹100.");
            } else if (amount > balance) {
                throw new InsufficientBalance("Insufficient balance in your account.");
            } else {
                System.out.println("Transaction successful. Please collect your cash: ₹" + amount);
                balance -= amount;
                System.out.println("Remaining balance: ₹" + balance);
            }
        } catch (IllegalArgumentException | InsufficientBalance e) {
            System.out.println(e.getMessage());
        }
    }
}
