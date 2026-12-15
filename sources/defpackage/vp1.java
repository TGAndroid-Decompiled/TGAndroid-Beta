package defpackage;
public final class vp1 implements Runnable {
    public final byte a;
    public final a00 b;

    public vp1(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(a00Var);
                return;
            default:
                op8 op8Var = (op8) a00Var.g2;
                yd2 yd2Var = op8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    op8Var.n.getDelegate().D1(op8Var.n, false);
                    return;
                }
                return;
        }
    }
}
