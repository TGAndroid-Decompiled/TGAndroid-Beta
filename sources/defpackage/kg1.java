package defpackage;
public final class kg1 extends o8 {
    public final vg1 p;

    public kg1(vg1 vg1Var, jg1 jg1Var) {
        super(jg1Var, -2, -2);
        this.p = vg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vg1 vg1Var = this.p;
        if (vg1Var.K0 != this) {
            return;
        }
        c41.e();
        vg1Var.K0 = null;
    }
}
