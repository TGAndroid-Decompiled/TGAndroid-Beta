package defpackage;
public final class ig1 extends m8 {
    public final wg1 o;

    public ig1(wg1 wg1Var, hg1 hg1Var) {
        super(hg1Var, -2, -2);
        this.o = wg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        wg1 wg1Var = this.o;
        if (wg1Var.H0 != this) {
            return;
        }
        v31.e();
        wg1Var.H0 = null;
    }
}
