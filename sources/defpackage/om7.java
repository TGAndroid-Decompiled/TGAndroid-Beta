package defpackage;

import android.content.Context;
public final class om7 extends a61 {
    public final byte m0;
    public final lz0 n0;

    public om7(lz0 lz0Var, Context context, rtb rtbVar, byte b) {
        super(rtbVar, context, true);
        this.m0 = b;
        this.n0 = lz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        lz0 lz0Var = this.n0;
        switch (b) {
            case 0:
                qm7 qm7Var = (qm7) lz0Var;
                if (qm7Var.e2 != 0.0f) {
                    z = false;
                }
                qm7Var.e2 = f;
                if (z) {
                    qm7Var.f2 = new ji2(qm7Var, (byte) 2);
                    qm7Var.U0(false);
                }
                return f;
            default:
                shc shcVar = (shc) lz0Var;
                if (shcVar.j2 != 0.0f) {
                    z = false;
                }
                shcVar.j2 = f;
                if (z) {
                    shcVar.k2 = new ji2(shcVar, (byte) 4);
                    shcVar.Z0(false);
                }
                return f;
        }
    }
}
