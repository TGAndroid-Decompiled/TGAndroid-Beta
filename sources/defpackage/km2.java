package defpackage;
public final class km2 implements n4b {
    public final im2 a;
    public final mm2 b;

    public km2(mm2 mm2Var, im2 im2Var) {
        this.b = mm2Var;
        this.a = im2Var;
    }

    @Override
    public final void n(int i) {
        mm2 mm2Var = this.b;
        mm2Var.s1 = i;
        mm2Var.y0(true);
    }

    @Override
    public final void q() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        im2 im2Var = this.a;
        im2Var.z(0 - im2Var.getScrollX(), measuredHeight - im2Var.getScrollY(), false);
    }
}
