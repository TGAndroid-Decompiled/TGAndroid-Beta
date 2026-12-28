package defpackage;

import android.content.Context;
public final class va4 extends o4f {
    public final byte T;

    public va4(kf9 kf9Var, Context context, int i, int i2, boolean z, w7f w7fVar, wie wieVar, byte b) {
        super(kf9Var, context, i, i2, z, w7fVar, wieVar);
        this.T = b;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(kg9Var);
        }
    }

    @Override
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == aje.c5) {
                    return -15921907;
                }
                return aje.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
