package defpackage;
public final class bo2 implements Runnable {
    public final byte a;
    public final go2 b;

    public bo2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                go2Var.i0();
                return;
            default:
                ws7 notificationCenter = go2Var.getNotificationCenter();
                int i = gg7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
