package defpackage;
public final class sy8 implements Runnable {
    public final byte a;
    public final vy8 b;
    public final int c;

    public sy8(vy8 vy8Var, int i, byte b) {
        this.a = b;
        this.b = vy8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vy8 vy8Var = this.b;
        switch (b) {
            case 0:
                vy8Var.b.e(i, vy8Var.d.i(i));
                return;
            default:
                vy8Var.b.e(i, vy8Var.d.i(i));
                return;
        }
    }
}
