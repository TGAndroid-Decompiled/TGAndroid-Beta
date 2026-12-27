package defpackage;
public final class ds2 implements Runnable {
    public final byte a;
    public final is2 b;

    public ds2(is2 is2Var, byte b) {
        this.a = b;
        this.b = is2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                is2Var.j0();
                return;
            default:
                e38 notificationCenter = is2Var.getNotificationCenter();
                int i = kq7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
