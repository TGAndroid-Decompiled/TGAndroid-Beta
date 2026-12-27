package defpackage;
public final class hi1 extends o8 {
    public final ui1 p;

    public hi1(ui1 ui1Var, gi1 gi1Var) {
        super(gi1Var, -2, -2);
        this.p = ui1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ui1 ui1Var = this.p;
        if (ui1Var.K0 != this) {
            return;
        }
        q51.e();
        ui1Var.K0 = null;
    }
}
