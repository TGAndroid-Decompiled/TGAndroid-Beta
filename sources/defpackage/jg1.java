package defpackage;
public final class jg1 extends n8 {
    public final xg1 p;

    public jg1(xg1 xg1Var, ig1 ig1Var) {
        super(ig1Var, -2, -2);
        this.p = xg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xg1 xg1Var = this.p;
        if (xg1Var.H0 != this) {
            return;
        }
        u31.e();
        xg1Var.H0 = null;
    }
}
