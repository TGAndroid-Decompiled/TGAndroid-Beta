package defpackage;
public final class uq1 extends n8 {
    public final za9 p;
    public final bw1 q;

    public uq1(bw1 bw1Var, ig1 ig1Var, za9 za9Var) {
        super(ig1Var, -2, -2);
        this.q = bw1Var;
        this.p = za9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        za9 za9Var = this.p;
        if (za9Var != null) {
            za9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.q;
        if (bw1Var.i9 == this) {
            u31 u31Var = u31.x;
            u31 u31Var2 = bw1Var.C1;
            if (u31Var == u31Var2 && u31Var2 != null) {
                u31Var2.b();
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
