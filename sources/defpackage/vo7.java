package defpackage;

import android.content.Context;
public final class vo7 extends o61 {
    public final byte m0;
    public final wz0 n0;

    public vo7(wz0 wz0Var, Context context, rxb rxbVar, byte b) {
        super(rxbVar, context, true);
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
                yo7 yo7Var = (yo7) wz0Var;
                if (yo7Var.e2 != 0.0f) {
                    z = false;
                }
                yo7Var.e2 = f;
                if (z) {
                    yo7Var.f2 = new ej2(yo7Var, (byte) 2);
                    yo7Var.U0(false);
                }
                return f;
            default:
                rlc rlcVar = (rlc) wz0Var;
                if (rlcVar.j2 != 0.0f) {
                    z = false;
                }
                rlcVar.j2 = f;
                if (z) {
                    rlcVar.k2 = new ej2(rlcVar, (byte) 4);
                    rlcVar.Z0(false);
                }
                return f;
        }
    }
}
