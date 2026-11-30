package defpackage;
public final class co2 implements Runnable {
    public final byte a;
    public final ho2 b;

    public co2(ho2 ho2Var, byte b) {
        this.a = b;
        this.b = ho2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                ho2Var.a0();
                return;
            default:
                lq7 notificationCenter = ho2Var.getNotificationCenter();
                int i = ef7.s5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
