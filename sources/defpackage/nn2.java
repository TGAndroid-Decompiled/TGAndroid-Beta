package defpackage;
public final class nn2 implements k6b {
    public final ln2 a;
    public final pn2 b;

    public nn2(pn2 pn2Var, ln2 ln2Var) {
        this.b = pn2Var;
        this.a = ln2Var;
    }

    @Override
    public final void j(int i) {
        pn2 pn2Var = this.b;
        pn2Var.s1 = i;
        pn2Var.A0(true);
    }

    @Override
    public final void o() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        ln2 ln2Var = this.a;
        ln2Var.z(0 - ln2Var.getScrollX(), measuredHeight - ln2Var.getScrollY(), false);
    }
}
