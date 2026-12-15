package defpackage;

import android.content.Context;
public final class bp7 extends o61 {
    public final byte m0;
    public final wz0 n0;

    public bp7(wz0 wz0Var, Context context, cyb cybVar, byte b) {
        super(cybVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) wz0Var;
                if (ep7Var.e2 != 0.0f) {
                    z = false;
                }
                ep7Var.e2 = f;
                if (z) {
                    ep7Var.f2 = new ej2(ep7Var, (byte) 2);
                    ep7Var.U0(false);
                }
                return f;
            default:
                dmc dmcVar = (dmc) wz0Var;
                if (dmcVar.j2 != 0.0f) {
                    z = false;
                }
                dmcVar.j2 = f;
                if (z) {
                    dmcVar.k2 = new ej2(dmcVar, (byte) 4);
                    dmcVar.Z0(false);
                }
                return f;
        }
    }
}
