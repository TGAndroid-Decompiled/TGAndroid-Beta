package defpackage;

import android.content.Context;
public final class n44 extends ebb {
    public final byte I3;
    public final o44 J3;

    public n44(o44 o44Var, Context context, int i, iwb iwbVar, int i2) {
        super(i, iwbVar, context);
        this.J3 = o44Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return be6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        n24 n24Var;
        f34 f34Var;
        super.O1(i);
        o44 o44Var = this.J3;
        a54 a54Var = o44Var.H;
        n44 n44Var = o44Var.r;
        boolean z2 = true;
        if (n44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = a54.U2;
        a54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (f34Var = a54Var.J) != null) {
            if (n44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            f34Var.n(z2);
        } else if (b == 0 && (n24Var = a54Var.C0) != null) {
            if (n44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            n24Var.p0 = z2;
            n24Var.invalidate();
        }
        o44Var.g(false);
    }
}
