package defpackage;
public final class ph1 extends o8 {
    public final ci1 p;

    public ph1(ci1 ci1Var, oh1 oh1Var) {
        super(oh1Var, -2, -2);
        this.p = ci1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ci1 ci1Var = this.p;
        if (ci1Var.K0 != this) {
            return;
        }
        w41.e();
        ci1Var.K0 = null;
    }
}
