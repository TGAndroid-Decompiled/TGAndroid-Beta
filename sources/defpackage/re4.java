package defpackage;

import android.content.Context;
public final class re4 extends suc {
    public final byte T;

    public re4(uo9 uo9Var, Context context, int i, int i2, boolean z, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, context, i, i2, z, dycVar, h8cVar);
        this.T = b;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(vp9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == l8c.c5) {
                    return -15921907;
                }
                return l8c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
