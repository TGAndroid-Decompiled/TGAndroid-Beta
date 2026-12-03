package defpackage;
public final class jp2 implements Runnable {
    public final byte a;
    public final op2 b;

    public jp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                op2Var.b0();
                return;
            default:
                es7 notificationCenter = op2Var.getNotificationCenter();
                int i = ah7.u5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
