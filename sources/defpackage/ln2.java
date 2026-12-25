package defpackage;
public final class ln2 implements l5b {
    public final jn2 a;
    public final nn2 b;

    public ln2(nn2 nn2Var, jn2 jn2Var) {
        this.b = nn2Var;
        this.a = jn2Var;
    }

    @Override
    public final void j(int i) {
        nn2 nn2Var = this.b;
        nn2Var.s1 = i;
        nn2Var.A0(true);
    }

    @Override
    public final void o() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        jn2 jn2Var = this.a;
        jn2Var.z(0 - jn2Var.getScrollX(), measuredHeight - jn2Var.getScrollY(), false);
    }
}
