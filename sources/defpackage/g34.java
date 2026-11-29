package defpackage;

import android.content.Context;
public final class g34 extends p5b {
    public final byte H3;
    public final h34 I3;

    public g34(h34 h34Var, Context context, int i, wqb wqbVar, int i2) {
        super(i, wqbVar, context);
        this.I3 = h34Var;
        this.H3 = i2;
    }

    @Override
    public final boolean D1() {
        return ga6.e(8200);
    }

    @Override
    public final void J1(int i) {
        boolean z;
        g14 g14Var;
        y14 y14Var;
        super.J1(i);
        h34 h34Var = this.I3;
        t34 t34Var = h34Var.H;
        g34 g34Var = h34Var.r;
        boolean z2 = true;
        if (g34Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = t34.U2;
        t34Var.L(z);
        byte b = this.H3;
        if (b == 1 && (y14Var = t34Var.J) != null) {
            if (g34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            y14Var.n(z2);
        } else if (b == 0 && (g14Var = t34Var.C0) != null) {
            if (g34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            g14Var.p0 = z2;
            g14Var.invalidate();
        }
        h34Var.g(false);
    }
}
