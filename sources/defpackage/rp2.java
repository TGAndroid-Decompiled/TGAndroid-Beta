package defpackage;
public final class rp2 implements Runnable {
    public final byte a;
    public final wp2 b;

    public rp2(wp2 wp2Var, byte b) {
        this.a = b;
        this.b = wp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                wp2Var.c0();
                return;
            default:
                ru7 notificationCenter = wp2Var.getNotificationCenter();
                int i = li7.w5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
