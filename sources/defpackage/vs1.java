package defpackage;
public final class vs1 extends q37 {
    public final zv1 l;

    public vs1(zv1 zv1Var, yr1 yr1Var, bs1 bs1Var) {
        super(yr1Var, bs1Var);
        this.l = zv1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.ub) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
