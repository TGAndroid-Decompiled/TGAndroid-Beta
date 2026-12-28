package defpackage;
public final class u39 implements Runnable {
    public final byte a;
    public final x39 b;
    public final int c;

    public u39(x39 x39Var, int i, byte b) {
        this.a = b;
        this.b = x39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x39 x39Var = this.b;
        switch (b) {
            case 0:
                x39Var.b.f(i, x39Var.d.i(i));
                return;
            default:
                x39Var.b.f(i, x39Var.d.i(i));
                return;
        }
    }
}
