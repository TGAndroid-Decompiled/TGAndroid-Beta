package defpackage;
public final class jg1 extends m8 {
    public final xg1 o;

    public jg1(xg1 xg1Var, ig1 ig1Var) {
        super(ig1Var, -2, -2);
        this.o = xg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xg1 xg1Var = this.o;
        if (xg1Var.H0 != this) {
            return;
        }
        t31.e();
        xg1Var.H0 = null;
    }
}
