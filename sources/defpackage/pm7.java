package defpackage;

import android.content.Context;
public final class pm7 extends a61 {
    public final byte m0;
    public final lz0 n0;

    public pm7(lz0 lz0Var, Context context, stb stbVar, byte b) {
        super(stbVar, context, true);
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
                rm7 rm7Var = (rm7) lz0Var;
                if (rm7Var.e2 != 0.0f) {
                    z = false;
                }
                rm7Var.e2 = f;
                if (z) {
                    rm7Var.f2 = new ji2(rm7Var, (byte) 2);
                    rm7Var.U0(false);
                }
                return f;
            default:
                thc thcVar = (thc) lz0Var;
                if (thcVar.j2 != 0.0f) {
                    z = false;
                }
                thcVar.j2 = f;
                if (z) {
                    thcVar.k2 = new ji2(thcVar, (byte) 4);
                    thcVar.Z0(false);
                }
                return f;
        }
    }
}
