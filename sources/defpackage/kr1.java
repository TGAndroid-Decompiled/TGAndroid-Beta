package defpackage;
public final class kr1 extends o8 {
    public final zv1 p;

    public kr1(zv1 zv1Var, ir1 ir1Var) {
        super(ir1Var, -2, -2);
        this.p = zv1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.p;
        if (zv1Var.k9 == this) {
            zv1Var.k9 = null;
            zv1Var.p9 = null;
            zv1Var.o9 = null;
            zv1Var.D0.R = true;
            if (zv1Var.l9) {
                zv1Var.x6(false, true, 0.0f);
            } else {
                zv1Var.l9 = true;
            }
            ps1 ps1Var = zv1Var.b0;
            if (ps1Var != null && ps1Var.getEditField() != null) {
                zv1Var.b0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
