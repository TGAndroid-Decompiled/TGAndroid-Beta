package defpackage;
public final class fj2 implements lpa {
    public final dj2 a;
    public final hj2 b;

    public fj2(hj2 hj2Var, dj2 dj2Var) {
        this.b = hj2Var;
        this.a = dj2Var;
    }

    @Override
    public final void l(int i) {
        hj2 hj2Var = this.b;
        hj2Var.t1 = i;
        hj2Var.F0(true);
    }

    @Override
    public final void n() {
        int measuredHeight = this.b.n1.getMeasuredHeight();
        dj2 dj2Var = this.a;
        dj2Var.z(0 - dj2Var.getScrollX(), measuredHeight - dj2Var.getScrollY(), false);
    }
}
