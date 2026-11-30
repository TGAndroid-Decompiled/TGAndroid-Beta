package defpackage;
public final class k62 implements Runnable {
    public final byte a;
    public final g72 b;
    public final int c;

    public k62(g72 g72Var, int i, byte b) {
        this.a = b;
        this.b = g72Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.g0(i, null);
                return;
            case 1:
                g72Var.c0(i);
                return;
            default:
                g72Var.g0(i, null);
                return;
        }
    }
}
