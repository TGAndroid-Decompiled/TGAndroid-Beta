package defpackage;
public final class bq2 implements Runnable {
    public final byte a;
    public final gq2 b;

    public bq2(gq2 gq2Var, byte b) {
        this.a = b;
        this.b = gq2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                gq2Var.b0();
                return;
            default:
                xw7 notificationCenter = gq2Var.getNotificationCenter();
                int i = pk7.w5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
