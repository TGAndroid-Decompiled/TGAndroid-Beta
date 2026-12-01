package defpackage;

import android.content.Context;
public final class p84 extends oec {
    public final byte Q;

    public p84(tb9 tb9Var, Context context, int i, int i2, boolean z, lhc lhcVar, ysb ysbVar, byte b) {
        super(tb9Var, context, i, i2, z, lhcVar, ysbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(yc9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == ctb.i5) {
                    return -15921907;
                }
                return ctb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
