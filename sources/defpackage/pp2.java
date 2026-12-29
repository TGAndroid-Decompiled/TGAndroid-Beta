package defpackage;
public final class pp2 implements Runnable {
    public final byte a;
    public final up2 b;

    public pp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.j0();
                return;
            default:
                ex7 notificationCenter = up2Var.getNotificationCenter();
                int i = mk7.A5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
