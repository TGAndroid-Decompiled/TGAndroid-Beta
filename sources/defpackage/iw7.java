package defpackage;

import android.content.Context;
public final class iw7 extends f81 {
    public final byte p0;
    public final k11 q0;

    public iw7(k11 k11Var, Context context, h8c h8cVar, byte b) {
        super(h8cVar, context, true);
        this.p0 = b;
        this.q0 = k11Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.p0;
        boolean z = true;
        k11 k11Var = this.q0;
        switch (b) {
            case 0:
                kw7 kw7Var = (kw7) k11Var;
                if (kw7Var.h2 != 0.0f) {
                    z = false;
                }
                kw7Var.h2 = f;
                if (z) {
                    kw7Var.i2 = new kl2(kw7Var, (byte) 2);
                    kw7Var.V0(false);
                }
                return f;
            default:
                bxc bxcVar = (bxc) k11Var;
                if (bxcVar.m2 != 0.0f) {
                    z = false;
                }
                bxcVar.m2 = f;
                if (z) {
                    bxcVar.n2 = new kl2(bxcVar, (byte) 4);
                    bxcVar.a1(false);
                }
                return f;
        }
    }
}
