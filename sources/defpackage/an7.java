package defpackage;

import android.content.Context;
public final class an7 extends b61 {
    public final byte m0;
    public final mz0 n0;

    public an7(mz0 mz0Var, Context context, hvb hvbVar, byte b) {
        super(hvbVar, context, true);
        this.m0 = b;
        this.n0 = mz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        mz0 mz0Var = this.n0;
        switch (b) {
            case 0:
                cn7 cn7Var = (cn7) mz0Var;
                if (cn7Var.e2 != 0.0f) {
                    z = false;
                }
                cn7Var.e2 = f;
                if (z) {
                    cn7Var.f2 = new ji2(cn7Var, (byte) 2);
                    cn7Var.U0(false);
                }
                return f;
            default:
                ijc ijcVar = (ijc) mz0Var;
                if (ijcVar.j2 != 0.0f) {
                    z = false;
                }
                ijcVar.j2 = f;
                if (z) {
                    ijcVar.k2 = new ji2(ijcVar, (byte) 4);
                    ijcVar.Z0(false);
                }
                return f;
        }
    }
}
