package defpackage;
public final class sp2 implements Runnable {
    public final byte a;
    public final xp2 b;

    public sp2(xp2 xp2Var, byte b) {
        this.a = b;
        this.b = xp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                xp2Var.b0();
                return;
            default:
                dv7 notificationCenter = xp2Var.getNotificationCenter();
                int i = xi7.w5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
