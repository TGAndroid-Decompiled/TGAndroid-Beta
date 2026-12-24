package defpackage;
public final class sg1 extends o8 {
    public final fh1 p;

    public sg1(fh1 fh1Var, rg1 rg1Var) {
        super(rg1Var, -2, -2);
        this.p = fh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fh1 fh1Var = this.p;
        if (fh1Var.H0 != this) {
            return;
        }
        b41.e();
        fh1Var.H0 = null;
    }
}
