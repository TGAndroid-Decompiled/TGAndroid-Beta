package defpackage;
public final class ir1 extends m8 {
    public final zv1 o;

    public ir1(zv1 zv1Var, gr1 gr1Var) {
        super(gr1Var, -2, -2);
        this.o = zv1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.o;
        if (zv1Var.h9 == this) {
            zv1Var.h9 = null;
            zv1Var.m9 = null;
            zv1Var.l9 = null;
            zv1Var.C0.R = true;
            if (zv1Var.i9) {
                zv1Var.y6(false, true, 0.0f);
            } else {
                zv1Var.i9 = true;
            }
            ns1 ns1Var = zv1Var.a0;
            if (ns1Var != null && ns1Var.getEditField() != null) {
                zv1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
