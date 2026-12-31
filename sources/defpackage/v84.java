package defpackage;

import android.content.Context;
public final class v84 extends kgf {
    public final byte T;

    public v84(rb9 rb9Var, Context context, int i, int i2, boolean z, rjf rjfVar, wue wueVar, byte b) {
        super(rb9Var, context, i, i2, z, rjfVar, wueVar);
        this.T = b;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(rc9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == ave.c5) {
                    return -15921907;
                }
                return ave.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
