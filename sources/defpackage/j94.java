package defpackage;

import android.content.Context;
public final class j94 extends kfc {
    public final byte Q;

    public j94(lc9 lc9Var, Context context, int i, int i2, boolean z, iic iicVar, rtb rtbVar, byte b) {
        super(lc9Var, context, i, i2, z, iicVar, rtbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(od9 od9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(od9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == wtb.i5) {
                    return -15921907;
                }
                return wtb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
