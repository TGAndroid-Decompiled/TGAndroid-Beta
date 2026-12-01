package defpackage;
public final class vo2 implements Runnable {
    public final byte a;
    public final ap2 b;

    public vo2(ap2 ap2Var, byte b) {
        this.a = b;
        this.b = ap2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                ap2Var.a0();
                return;
            default:
                nr7 notificationCenter = ap2Var.getNotificationCenter();
                int i = fg7.s5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
