package defpackage;
public final class pg1 extends o8 {
    public final dh1 p;

    public pg1(dh1 dh1Var, og1 og1Var) {
        super(og1Var, -2, -2);
        this.p = dh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        dh1 dh1Var = this.p;
        if (dh1Var.H0 != this) {
            return;
        }
        z31.e();
        dh1Var.H0 = null;
    }
}
