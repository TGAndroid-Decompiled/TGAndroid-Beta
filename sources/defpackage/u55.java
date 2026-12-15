package defpackage;
public final class u55 implements Runnable {
    public final byte a;
    public final p14 b;
    public final int c;

    public u55(p14 p14Var, int i, byte b) {
        this.a = b;
        this.b = p14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p14 p14Var = this.b;
        switch (b) {
            case 0:
                n27 n27Var = ((w55) ((lp3) p14Var.f).d).d;
                if (n27Var != null) {
                    n27Var.j(i);
                    return;
                }
                return;
            default:
                n27 n27Var2 = ((w55) ((lp3) p14Var.f).d).d;
                if (n27Var2 != null) {
                    n27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
