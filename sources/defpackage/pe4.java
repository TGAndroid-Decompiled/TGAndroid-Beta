package defpackage;

import android.content.Context;
public final class pe4 extends jtc {
    public final byte T;

    public pe4(un9 un9Var, Context context, int i, int i2, boolean z, vwc vwcVar, z6c z6cVar, byte b) {
        super(un9Var, context, i, i2, z, vwcVar, z6cVar);
        this.T = b;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(vo9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == d7c.c5) {
                    return -15921907;
                }
                return d7c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
