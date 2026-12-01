package defpackage;

import android.content.Context;
public final class o84 extends lec {
    public final byte Q;

    public o84(qb9 qb9Var, Context context, int i, int i2, boolean z, ihc ihcVar, vsb vsbVar, byte b) {
        super(qb9Var, context, i, i2, z, ihcVar, vsbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(vc9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == zsb.i5) {
                    return -15921907;
                }
                return zsb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
