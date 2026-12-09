package defpackage;
public final class ur1 extends o8 {
    public final kw1 p;

    public ur1(kw1 kw1Var, sr1 sr1Var) {
        super(sr1Var, -2, -2);
        this.p = kw1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        kw1 kw1Var = this.p;
        if (kw1Var.i9 == this) {
            kw1Var.i9 = null;
            kw1Var.n9 = null;
            kw1Var.m9 = null;
            kw1Var.C0.R = true;
            if (kw1Var.j9) {
                kw1Var.y6(false, true, 0.0f);
            } else {
                kw1Var.j9 = true;
            }
            ys1 ys1Var = kw1Var.a0;
            if (ys1Var != null && ys1Var.getEditField() != null) {
                kw1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
