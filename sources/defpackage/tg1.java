package defpackage;
public final class tg1 extends o8 {
    public final hh1 p;

    public tg1(hh1 hh1Var, sg1 sg1Var) {
        super(sg1Var, -2, -2);
        this.p = hh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        hh1 hh1Var = this.p;
        if (hh1Var.H0 != this) {
            return;
        }
        e41.e();
        hh1Var.H0 = null;
    }
}
