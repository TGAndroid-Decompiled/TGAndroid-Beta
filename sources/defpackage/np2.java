package defpackage;
public final class np2 implements Runnable {
    public final byte a;
    public final sp2 b;

    public np2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.b0();
                return;
            default:
                yt7 notificationCenter = sp2Var.getNotificationCenter();
                int i = qh7.w5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
