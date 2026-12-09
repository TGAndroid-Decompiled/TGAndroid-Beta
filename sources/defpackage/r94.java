package defpackage;

import android.content.Context;
public final class r94 extends bic {
    public final byte Q;

    public r94(hf9 hf9Var, Context context, int i, int i2, boolean z, zkc zkcVar, iwb iwbVar, byte b) {
        super(hf9Var, context, i, i2, z, zkcVar, iwbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ig9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == nwb.i5) {
                    return -15921907;
                }
                return nwb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
