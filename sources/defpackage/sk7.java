package defpackage;

import android.content.Context;
public final class sk7 extends c61 {
    public final byte m0;
    public final nz0 n0;

    public sk7(nz0 nz0Var, Context context, wqb wqbVar, byte b) {
        super(wqbVar, context, true);
        this.m0 = b;
        this.n0 = nz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        nz0 nz0Var = this.n0;
        switch (b) {
            case 0:
                uk7 uk7Var = (uk7) nz0Var;
                if (uk7Var.i2 != 0.0f) {
                    z = false;
                }
                uk7Var.i2 = f;
                if (z) {
                    uk7Var.j2 = new bi2(uk7Var, (byte) 2);
                    uk7Var.a1(false);
                }
                return f;
            default:
                uec uecVar = (uec) nz0Var;
                if (uecVar.n2 != 0.0f) {
                    z = false;
                }
                uecVar.n2 = f;
                if (z) {
                    uecVar.o2 = new bi2(uecVar, (byte) 4);
                    uecVar.f1(false);
                }
                return f;
        }
    }
}
