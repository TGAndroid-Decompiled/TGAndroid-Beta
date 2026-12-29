package defpackage;
public final class hr1 extends m8 {
    public final ne9 p;
    public final yv1 q;

    public hr1(yv1 yv1Var, yg1 yg1Var, ne9 ne9Var) {
        super(yg1Var, -2, -2);
        this.q = yv1Var;
        this.p = ne9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        ne9 ne9Var = this.p;
        if (ne9Var != null) {
            ne9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.q;
        if (yv1Var.p9 == this) {
            o41 o41Var = o41.x;
            o41 o41Var2 = yv1Var.G1;
            if (o41Var == o41Var2 && o41Var2 != null) {
                o41Var2.b();
                yv1Var.G1 = null;
            }
            yv1Var.p9 = null;
            yv1Var.u9 = null;
            yv1Var.t9 = null;
            yv1Var.G0.R = true;
            if (yv1Var.q9) {
                yv1Var.F6(false, true, 0.0f);
            } else {
                yv1Var.q9 = true;
            }
            ts1 ts1Var = yv1Var.e0;
            if (ts1Var != null && ts1Var.getEditField() != null) {
                yv1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
