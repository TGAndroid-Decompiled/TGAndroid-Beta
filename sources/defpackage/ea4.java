package defpackage;

import android.content.Context;
public final class ea4 extends jmc {
    public final byte Q;

    public ea4(bi9 bi9Var, Context context, int i, int i2, boolean z, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, context, i, i2, z, vpcVar, k0cVar);
        this.Q = b;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(cj9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == p0c.c5) {
                    return -15921907;
                }
                return p0c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
