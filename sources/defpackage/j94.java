package defpackage;

import android.content.Context;
public final class j94 extends lfc {
    public final byte Q;

    public j94(mc9 mc9Var, Context context, int i, int i2, boolean z, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, context, i, i2, z, jicVar, stbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(pd9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == xtb.i5) {
                    return -15921907;
                }
                return xtb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
