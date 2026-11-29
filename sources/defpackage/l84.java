package defpackage;

import android.content.Context;
public final class l84 extends ncc {
    public final byte Q;

    public l84(u99 u99Var, Context context, int i, int i2, boolean z, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, context, i, i2, z, kfcVar, wqbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(xa9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == brb.i5) {
                    return -15921907;
                }
                return brb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
