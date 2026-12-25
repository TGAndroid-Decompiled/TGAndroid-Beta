package defpackage;
public final class li1 extends o8 {
    public final yi1 p;

    public li1(yi1 yi1Var, ki1 ki1Var) {
        super(ki1Var, -2, -2);
        this.p = yi1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yi1 yi1Var = this.p;
        if (yi1Var.K0 != this) {
            return;
        }
        u51.e();
        yi1Var.K0 = null;
    }
}
