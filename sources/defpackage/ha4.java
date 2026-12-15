package defpackage;

import android.content.Context;
public final class ha4 extends vjc {
    public final byte Q;

    public ha4(gg9 gg9Var, Context context, int i, int i2, boolean z, vmc vmcVar, cyb cybVar, byte b) {
        super(gg9Var, context, i, i2, z, vmcVar, cybVar);
        this.Q = b;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(hh9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == gyb.c5) {
                    return -15921907;
                }
                return gyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
