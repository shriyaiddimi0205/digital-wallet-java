
import java.util.Scanner;
class Wallet {
    double balance = 0;
    static double cashbackRate = 0.02; // 2%

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit!");
        }
    }

    void transfer(Wallet receiver, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } 
        else if (amount > balance) {
            System.out.println("Not enough balance!");
        } 
        else {
            balance -= amount;
            receiver.balance += amount;

            double cashback = amount * cashbackRate;
            balance += cashback;

            System.out.println("Transfer done!");
            System.out.println("Cashback: " + cashback);
        }
    }

    void showBalance(String name) {
        System.out.println(name + " Balance: " + balance);
    }
}

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet();

        System.out.print("Enter money for Wallet 1: ");
        w1.deposit(sc.nextDouble());

        System.out.print("Enter money for Wallet 2: ");
        w2.deposit(sc.nextDouble());

        w1.showBalance("Wallet 1");
        w2.showBalance("Wallet 2");

        System.out.print("Enter transfer amount: ");
        double amt = sc.nextDouble();

        w1.transfer(w2, amt);

        System.out.println("\nFinal Balances:");
        w1.showBalance("Wallet 1");
        w2.showBalance("Wallet 2");
    }
}