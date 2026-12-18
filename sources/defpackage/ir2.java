package defpackage;
public final class ir2 implements Runnable {
    public final byte a;
    public final nr2 b;

    public ir2(nr2 nr2Var, byte b) {
        this.a = b;
        this.b = nr2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr2 nr2Var = this.b;
        switch (b) {
            case 0:
                nr2Var.i0();
                return;
            default:
                v18 notificationCenter = nr2Var.getNotificationCenter();
                int i = ep7.z5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
