package defpackage;

import android.content.Context;
public final class fq7 extends w61 {
    public final byte p0;
    public final d01 q0;

    public fq7(d01 d01Var, Context context, ule uleVar, byte b) {
        super(uleVar, context, true);
        this.p0 = b;
        this.q0 = d01Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        d01 d01Var = this.q0;
        switch (b) {
            case 0:
                hq7 hq7Var = (hq7) d01Var;
                if (hq7Var.h2 != 0.0f) {
                    z = false;
                }
                hq7Var.h2 = f;
                if (z) {
                    hq7Var.i2 = new pi2(hq7Var, (byte) 2);
                    hq7Var.V0(false);
                }
                return f;
            default:
                naf nafVar = (naf) d01Var;
                if (nafVar.m2 != 0.0f) {
                    z = false;
                }
                nafVar.m2 = f;
                if (z) {
                    nafVar.n2 = new pi2(nafVar, (byte) 4);
                    nafVar.a1(false);
                }
                return f;
        }
    }
}
