package defpackage;

import android.content.Context;
public final class t74 extends jdc {
    public final byte Q;

    public t74(ra9 ra9Var, Context context, int i, int i2, boolean z, ggc ggcVar, trb trbVar, byte b) {
        super(ra9Var, context, i, i2, z, ggcVar, trbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ub9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == xrb.i5) {
                    return -15921907;
                }
                return xrb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
