package defpackage;
public final class op2 implements Runnable {
    public final byte a;
    public final tp2 b;

    public op2(tp2 tp2Var, byte b) {
        this.a = b;
        this.b = tp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                tp2Var.j0();
                return;
            default:
                yv7 notificationCenter = tp2Var.getNotificationCenter();
                int i = gj7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
