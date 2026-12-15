package defpackage;
public final class dq2 implements Runnable {
    public final byte a;
    public final iq2 b;

    public dq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                iq2Var.c0();
                return;
            default:
                rv7 notificationCenter = iq2Var.getNotificationCenter();
                int i = lj7.w5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
