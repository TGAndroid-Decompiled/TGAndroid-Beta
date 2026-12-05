package defpackage;

import android.content.Context;
public final class j94 extends ahc {
    public final byte Q;

    public j94(td9 td9Var, Context context, int i, int i2, boolean z, yjc yjcVar, hvb hvbVar, byte b) {
        super(td9Var, context, i, i2, z, yjcVar, hvbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ue9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == lvb.i5) {
                    return -15921907;
                }
                return lvb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
