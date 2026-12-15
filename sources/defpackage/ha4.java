package defpackage;

import android.content.Context;
public final class ha4 extends tjc {
    public final byte Q;

    public ha4(eg9 eg9Var, Context context, int i, int i2, boolean z, smc smcVar, ayb aybVar, byte b) {
        super(eg9Var, context, i, i2, z, smcVar, aybVar);
        this.Q = b;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(fh9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == eyb.c5) {
                    return -15921907;
                }
                return eyb.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
