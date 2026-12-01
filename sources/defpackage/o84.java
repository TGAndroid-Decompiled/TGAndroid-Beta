package defpackage;

import android.content.Context;
public final class o84 extends qec {
    public final byte Q;

    public o84(ub9 ub9Var, Context context, int i, int i2, boolean z, ohc ohcVar, atb atbVar, byte b) {
        super(ub9Var, context, i, i2, z, ohcVar, atbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(zc9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == etb.i5) {
                    return -15921907;
                }
                return etb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
