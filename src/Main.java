import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Введите количество секунд: ");
    int seconds = scanner.nextInt();
    int hours = seconds / 3600;
    int minutes = (seconds % 3600) / 60;
    int remainingSeconds = seconds % 60;

    System.out.println();
    System.out.println("Время: " + hours + " ч " + minutes + " мин " + remainingSeconds + " сек.");

    scanner.close();
}