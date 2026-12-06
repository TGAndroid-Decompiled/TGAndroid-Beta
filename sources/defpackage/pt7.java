package defpackage;
public final class pt7 implements Runnable {
    public final byte a;
    public final yt7 b;

    public pt7(yt7 yt7Var, byte b) {
        this.a = b;
        this.b = yt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                yt7Var.c();
                return;
            case 1:
                yt7Var.getClass();
                yt7Var.i = new pt7(yt7Var, (byte) 2);
                return;
            default:
                yt7Var.o();
                return;
        }
    }
}
