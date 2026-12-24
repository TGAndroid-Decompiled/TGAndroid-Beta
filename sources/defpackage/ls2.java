package defpackage;
public final class ls2 implements Runnable {
    public final byte a;
    public final qs2 b;

    public ls2(qs2 qs2Var, byte b) {
        this.a = b;
        this.b = qs2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                qs2Var.i0();
                return;
            default:
                j38 notificationCenter = qs2Var.getNotificationCenter();
                int i = pq7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
