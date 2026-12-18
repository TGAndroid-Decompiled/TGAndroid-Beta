package defpackage;

import android.content.Context;
public final class md4 extends ksc {
    public final byte T;

    public md4(bn9 bn9Var, Context context, int i, int i2, boolean z, rvc rvcVar, f6c f6cVar, byte b) {
        super(bn9Var, context, i, i2, z, rvcVar, f6cVar);
        this.T = b;
    }

    @Override
    public final boolean D(co9 co9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(co9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == j6c.c5) {
                    return -15921907;
                }
                return j6c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
