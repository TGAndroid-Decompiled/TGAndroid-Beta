package defpackage;

import android.content.Context;
public final class a54 extends neb {
    public final byte H3;
    public final b54 I3;

    public a54(b54 b54Var, Context context, int i, k0c k0cVar, int i2) {
        super(i, k0cVar, context);
        this.I3 = b54Var;
        this.H3 = i2;
    }

    @Override
    public final boolean J1() {
        return nf6.e(8200);
    }

    @Override
    public final void P1(int i) {
        boolean z;
        b34 b34Var;
        t34 t34Var;
        super.P1(i);
        b54 b54Var = this.I3;
        n54 n54Var = b54Var.H;
        a54 a54Var = b54Var.r;
        boolean z2 = true;
        if (a54Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = n54.T2;
        n54Var.L(z);
        byte b = this.H3;
        if (b == 1 && (t34Var = n54Var.J) != null) {
            if (a54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            t34Var.n(z2);
        } else if (b == 0 && (b34Var = n54Var.C0) != null) {
            if (a54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b34Var.p0 = z2;
            b34Var.invalidate();
        }
        b54Var.g(false);
    }
}
