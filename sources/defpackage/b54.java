package defpackage;

import android.content.Context;
public final class b54 extends qcb {
    public final byte I3;
    public final c54 J3;

    public b54(c54 c54Var, Context context, int i, yxb yxbVar, int i2) {
        super(i, yxbVar, context);
        this.J3 = c54Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return ye6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        b34 b34Var;
        t34 t34Var;
        super.O1(i);
        c54 c54Var = this.J3;
        o54 o54Var = c54Var.H;
        b54 b54Var = c54Var.r;
        boolean z2 = true;
        if (b54Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = o54.U2;
        o54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (t34Var = o54Var.J) != null) {
            if (b54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            t34Var.n(z2);
        } else if (b == 0 && (b34Var = o54Var.C0) != null) {
            if (b54Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b34Var.p0 = z2;
            b34Var.invalidate();
        }
        c54Var.g(false);
    }
}
