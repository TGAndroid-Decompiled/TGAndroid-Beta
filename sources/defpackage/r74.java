package defpackage;

import android.content.Context;
public final class r74 extends ccc {
    public final byte Q;

    public r74(l99 l99Var, Context context, int i, int i2, boolean z, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, context, i, i2, z, zecVar, kqbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(na9 na9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(na9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == pqb.i5) {
                    return -15921907;
                }
                return pqb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
