package defpackage;

import android.content.Context;
public final class ke4 extends wde {
    public final byte T;

    public ke4(oo9 oo9Var, Context context, int i, int i2, boolean z, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, context, i, i2, z, jheVar, krdVar);
        this.T = b;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(pp9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == ord.c5) {
                    return -15921907;
                }
                return ord.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
