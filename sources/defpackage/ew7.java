package defpackage;

import android.content.Context;
public final class ew7 extends z71 {
    public final byte p0;
    public final e11 q0;

    public ew7(e11 e11Var, Context context, krd krdVar, byte b) {
        super(krdVar, context, true);
        this.p0 = b;
        this.q0 = e11Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        e11 e11Var = this.q0;
        switch (b) {
            case 0:
                gw7 gw7Var = (gw7) e11Var;
                if (gw7Var.h2 != 0.0f) {
                    z = false;
                }
                gw7Var.h2 = f;
                if (z) {
                    gw7Var.i2 = new bl2(gw7Var, (byte) 2);
                    gw7Var.V0(false);
                }
                return f;
            default:
                gge ggeVar = (gge) e11Var;
                if (ggeVar.m2 != 0.0f) {
                    z = false;
                }
                ggeVar.m2 = f;
                if (z) {
                    ggeVar.n2 = new bl2(ggeVar, (byte) 4);
                    ggeVar.a1(false);
                }
                return f;
        }
    }
}
