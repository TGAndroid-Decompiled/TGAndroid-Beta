package defpackage;
public final class gj2 implements tqa {
    public final ej2 a;
    public final ij2 b;

    public gj2(ij2 ij2Var, ej2 ej2Var) {
        this.b = ij2Var;
        this.a = ej2Var;
    }

    @Override
    public final void l(int i) {
        ij2 ij2Var = this.b;
        ij2Var.t1 = i;
        ij2Var.F0(true);
    }

    @Override
    public final void o() {
        int measuredHeight = this.b.n1.getMeasuredHeight();
        ej2 ej2Var = this.a;
        ej2Var.z(0 - ej2Var.getScrollX(), measuredHeight - ej2Var.getScrollY(), false);
    }
}
