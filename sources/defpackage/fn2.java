package defpackage;
public final class fn2 implements d6b {
    public final dn2 a;
    public final hn2 b;

    public fn2(hn2 hn2Var, dn2 dn2Var) {
        this.b = hn2Var;
        this.a = dn2Var;
    }

    @Override
    public final void m(int i) {
        hn2 hn2Var = this.b;
        hn2Var.s1 = i;
        hn2Var.A0(true);
    }

    @Override
    public final void p() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        dn2 dn2Var = this.a;
        dn2Var.z(0 - dn2Var.getScrollX(), measuredHeight - dn2Var.getScrollY(), false);
    }
}
