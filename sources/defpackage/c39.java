package defpackage;
public final class c39 implements Runnable {
    public final byte a;
    public final g39 b;
    public final int c;

    public c39(g39 g39Var, int i, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.b.f(i, g39Var.d.i(i));
                return;
            default:
                g39Var.b.f(i, g39Var.d.i(i));
                return;
        }
    }
}
