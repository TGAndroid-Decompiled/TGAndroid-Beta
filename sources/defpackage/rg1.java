package defpackage;
public final class rg1 extends o8 {
    public final fh1 p;

    public rg1(fh1 fh1Var, qg1 qg1Var) {
        super(qg1Var, -2, -2);
        this.p = fh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fh1 fh1Var = this.p;
        if (fh1Var.H0 != this) {
            return;
        }
        e41.e();
        fh1Var.H0 = null;
    }
}
