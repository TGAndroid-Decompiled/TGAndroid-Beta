package defpackage;
public final class pr1 implements Runnable {
    public final byte a;
    public final g10 b;

    public pr1(g10 g10Var, byte b) {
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
                yx8 yx8Var = (yx8) g10Var.j2;
                eg2 eg2Var = yx8Var.n;
                if (eg2Var != null && eg2Var.getDelegate() != null) {
                    yx8Var.n.getDelegate().h1(yx8Var.n, false);
                    return;
                }
                return;
        }
    }
}
