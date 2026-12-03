package defpackage;
public final class ip2 implements Runnable {
    public final byte a;
    public final np2 b;

    public ip2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.b0();
                return;
            default:
                ds7 notificationCenter = np2Var.getNotificationCenter();
                int i = yg7.s5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
