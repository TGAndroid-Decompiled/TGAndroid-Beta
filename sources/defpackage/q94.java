package defpackage;

import android.content.Context;
public final class q94 extends rhc {
    public final byte Q;

    public q94(ye9 ye9Var, Context context, int i, int i2, boolean z, qkc qkcVar, ewb ewbVar, byte b) {
        super(ye9Var, context, i, i2, z, qkcVar, ewbVar);
        this.Q = b;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(zf9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == jwb.i5) {
                    return -15921907;
                }
                return jwb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
