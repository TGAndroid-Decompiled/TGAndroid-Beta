package defpackage;
public final class js2 implements Runnable {
    public final byte a;
    public final os2 b;

    public js2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                os2Var.i0();
                return;
            default:
                v28 notificationCenter = os2Var.getNotificationCenter();
                int i = cq7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
