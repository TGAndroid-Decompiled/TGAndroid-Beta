package defpackage;
public final class vg1 extends o8 {
    public final ih1 p;

    public vg1(ih1 ih1Var, ug1 ug1Var) {
        super(ug1Var, -2, -2);
        this.p = ih1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ih1 ih1Var = this.p;
        if (ih1Var.H0 != this) {
            return;
        }
        e41.e();
        ih1Var.H0 = null;
    }
}
