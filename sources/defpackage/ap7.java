package defpackage;

import android.content.Context;
public final class ap7 extends v61 {
    public final byte p0;
    public final d01 q0;

    public ap7(d01 d01Var, Context context, wie wieVar, byte b) {
        super(wieVar, context, true);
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
                cp7 cp7Var = (cp7) d01Var;
                if (cp7Var.h2 != 0.0f) {
                    z = false;
                }
                cp7Var.h2 = f;
                if (z) {
                    cp7Var.i2 = new oi2(cp7Var, (byte) 2);
                    cp7Var.V0(false);
                }
                return f;
            default:
                u6f u6fVar = (u6f) d01Var;
                if (u6fVar.m2 != 0.0f) {
                    z = false;
                }
                u6fVar.m2 = f;
                if (z) {
                    u6fVar.n2 = new oi2(u6fVar, (byte) 4);
                    u6fVar.a1(false);
                }
                return f;
        }
    }
}
