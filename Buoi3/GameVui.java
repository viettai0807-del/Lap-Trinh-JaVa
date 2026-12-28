import java.util.Random;
import java.util.Scanner;

public class GameVui {
    private static final int MIN = 0;
    private static final int MAX = 100;
    private static final int SO_LAN_SAI_CHO_PHEP = 7; // sai quá 7 lần thì Game over

    private static final Scanner sc = new Scanner(System.in, "UTF-8");

    public static void main(String[] args) {
        Random random = new Random();
        do {
            // nextInt(101) cho ra số từ 0 đến 100
            choiMotVan(random.nextInt(MAX - MIN + 1) + MIN);
        } while (muonChoiTiep());

        System.out.println("Cam on ban da choi. Hen gap lai");
    }

    private static void choiMotVan(int soBiMat) {
        int soLanSai = 0;
        System.out.println("\n===== GAME ĐOAN SO =====");
        System.out.println("Máy đa chon 1 so tu " + MIN + " đen " + MAX + ".");
        System.out.println("Ban duoc doan sai so toi da " + SO_LAN_SAI_CHO_PHEP + " lan.");

        while (soLanSai <= SO_LAN_SAI_CHO_PHEP) {
            int doan = nhapSo();

            if (doan == soBiMat) {
                System.out.println("YOU WIN! So cua may la " + soBiMat
                        + ". Ban doan " + (soLanSai + 1) + " lan la trung.");
                return;
            }

            soLanSai++;
            System.out.println(doan < soBiMat
                    ? "Sai roi! So ban doan NHO HON so cua may."
                    : "Sai roi! So ban doan LON HON so cua may.");

            if (soLanSai <= SO_LAN_SAI_CHO_PHEP) {
                System.out.println("Đã sai " + soLanSai + " lần, còn được sai thêm "
                        + (SO_LAN_SAI_CHO_PHEP - soLanSai) + " lần.");
            }
        }

        System.out.println("GAME OVER! Số của máy là " + soBiMat + ".");
    }

    // Nhập lại đến khi hợp lệ, nhập bậy không bị tính là đoán sai
    private static int nhapSo() {
        while (true) {
            System.out.print("\nNhập số thím đoán: ");
            try {
                int so = Integer.parseInt(docDong());
                if (so >= MIN && so <= MAX) {
                    return so;
                }
            } catch (NumberFormatException e) {
                // rơi xuống thông báo lỗi bên dưới
            }
            System.out.println("Vui lòng nhập số nguyên từ " + MIN + " đến " + MAX + ".");
        }
    }

    private static boolean muonChoiTiep() {
        while (true) {
            System.out.print("\nThím muốn chơi nữa không? (y/n): ");
            String traLoi = docDong();
            if (traLoi.equalsIgnoreCase("y")) return true;
            if (traLoi.equalsIgnoreCase("n")) return false;
            System.out.println("Chỉ nhập y hoặc n thôi nha.");
        }
    }

    private static String docDong() {
        if (!sc.hasNextLine()) {
            System.out.println("\nKết thúc game.");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }
}