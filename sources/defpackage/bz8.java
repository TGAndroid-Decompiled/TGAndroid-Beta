package defpackage;
public final class bz8 implements Runnable {
    public final byte a;
    public final lz8 b;

    public bz8(lz8 lz8Var, byte b) {
        this.a = b;
        this.b = lz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                lz8Var.c();
                return;
            case 1:
                lz8Var.d();
                return;
            case 2:
                lz8Var.g(false);
                return;
            default:
                lz8Var.e();
                return;
        }
    }
}
