package defpackage;

import android.content.Context;
public final class ga4 extends rjc {
    public final byte Q;

    public ga4(dg9 dg9Var, Context context, int i, int i2, boolean z, qmc qmcVar, yxb yxbVar, byte b) {
        super(dg9Var, context, i, i2, z, qmcVar, yxbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(eh9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == cyb.c5) {
                    return -15921907;
                }
                return cyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
