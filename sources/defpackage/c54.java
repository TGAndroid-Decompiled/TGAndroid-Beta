package defpackage;

import android.content.Context;
public final class c54 extends tcb {
    public final byte I3;
    public final d54 J3;

    public c54(d54 d54Var, Context context, int i, cyb cybVar, int i2) {
        super(i, cybVar, context);
        this.J3 = d54Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return bf6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        c34 c34Var;
        u34 u34Var;
        super.O1(i);
        d54 d54Var = this.J3;
        p54 p54Var = d54Var.H;
        c54 c54Var = d54Var.r;
        boolean z2 = true;
        if (c54Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = p54.U2;
        p54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (u34Var = p54Var.J) != null) {
            if (c54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            u34Var.n(z2);
        } else if (b == 0 && (c34Var = p54Var.C0) != null) {
            if (c54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            c34Var.p0 = z2;
            c34Var.invalidate();
        }
        d54Var.g(false);
    }
}
