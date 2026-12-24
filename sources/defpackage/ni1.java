package defpackage;
public final class ni1 extends o8 {
    public final aj1 p;

    public ni1(aj1 aj1Var, mi1 mi1Var) {
        super(mi1Var, -2, -2);
        this.p = aj1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        aj1 aj1Var = this.p;
        if (aj1Var.K0 != this) {
            return;
        }
        w51.e();
        aj1Var.K0 = null;
    }
}
