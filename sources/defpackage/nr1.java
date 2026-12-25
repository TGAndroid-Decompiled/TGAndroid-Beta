package defpackage;
public final class nr1 implements Runnable {
    public final byte a;
    public final g10 b;

    public nr1(g10 g10Var, byte b) {
        this.a = b;
        this.b = g10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g10 g10Var = this.b;
        switch (b) {
            case 0:
                cn.I3(g10Var);
                return;
            default:
                yw8 yw8Var = (yw8) g10Var.j2;
                dg2 dg2Var = yw8Var.n;
                if (dg2Var != null && dg2Var.getDelegate() != null) {
                    yw8Var.n.getDelegate().g1(yw8Var.n, false);
                    return;
                }
                return;
        }
    }
}
