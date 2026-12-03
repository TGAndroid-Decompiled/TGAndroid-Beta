package defpackage;
public final class uq1 extends m8 {
    public final q99 o;
    public final bw1 p;

    public uq1(bw1 bw1Var, ig1 ig1Var, q99 q99Var) {
        super(ig1Var, -2, -2);
        this.p = bw1Var;
        this.o = q99Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        q99 q99Var = this.o;
        if (q99Var != null) {
            q99Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.p;
        if (bw1Var.i9 == this) {
            t31 t31Var = t31.x;
            t31 t31Var2 = bw1Var.C1;
            if (t31Var == t31Var2 && t31Var2 != null) {
                t31Var2.b();
                bw1Var.C1 = null;
            }
            bw1Var.i9 = null;
            bw1Var.n9 = null;
            bw1Var.m9 = null;
            bw1Var.C0.R = true;
            if (bw1Var.j9) {
                bw1Var.y6(false, true, 0.0f);
            } else {
                bw1Var.j9 = true;
            }
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var != null && ns1Var.getEditField() != null) {
                bw1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
