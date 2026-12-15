package defpackage;

import android.content.Context;
public final class ea4 extends kjc {
    public final byte Q;

    public ea4(ag9 ag9Var, Context context, int i, int i2, boolean z, jmc jmcVar, rxb rxbVar, byte b) {
        super(ag9Var, context, i, i2, z, jmcVar, rxbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(bh9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == vxb.c5) {
                    return -15921907;
                }
                return vxb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
