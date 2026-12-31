package defpackage;
public final class oq1 extends o8 {
    public final c99 p;
    public final wu1 q;

    public oq1(wu1 wu1Var, jg1 jg1Var, c99 c99Var) {
        super(jg1Var, -2, -2);
        this.q = wu1Var;
        this.p = c99Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        c99 c99Var = this.p;
        if (c99Var != null) {
            c99Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        wu1 wu1Var = this.q;
        if (wu1Var.p9 == this) {
            c41 c41Var = c41.x;
            c41 c41Var2 = wu1Var.G1;
            if (c41Var == c41Var2 && c41Var2 != null) {
                c41Var2.b();
                wu1Var.G1 = null;
            }
            wu1Var.p9 = null;
            wu1Var.u9 = null;
            wu1Var.t9 = null;
            wu1Var.G0.R = true;
            if (wu1Var.q9) {
                wu1Var.F6(false, true, 0.0f);
            } else {
                wu1Var.q9 = true;
            }
            xr1 xr1Var = wu1Var.e0;
            if (xr1Var != null && xr1Var.getEditField() != null) {
                wu1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
