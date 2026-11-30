package defpackage;

import android.content.Context;
public final class n24 extends o6b {
    public final byte H3;
    public final o24 I3;

    public n24(o24 o24Var, Context context, int i, trb trbVar, int i2) {
        super(i, trbVar, context);
        this.I3 = o24Var;
        this.H3 = i2;
    }

    @Override
    public final boolean E1() {
        return oa6.e(8200);
    }

    @Override
    public final void K1(int i) {
        boolean z;
        n04 n04Var;
        f14 f14Var;
        super.K1(i);
        o24 o24Var = this.I3;
        a34 a34Var = o24Var.H;
        n24 n24Var = o24Var.r;
        boolean z2 = true;
        if (n24Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = a34.U2;
        a34Var.L(z);
        byte b = this.H3;
        if (b == 1 && (f14Var = a34Var.J) != null) {
            if (n24Var.getSelectedCategory() != null) {
                z2 = false;
            }
            f14Var.n(z2);
        } else if (b == 0 && (n04Var = a34Var.C0) != null) {
            if (n24Var.getSelectedCategory() != null) {
                z2 = false;
            }
            n04Var.p0 = z2;
            n04Var.invalidate();
        }
        o24Var.g(false);
    }
}
