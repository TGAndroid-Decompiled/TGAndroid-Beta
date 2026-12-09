package defpackage;

import android.content.Context;
public final class mo7 extends l61 {
    public final byte m0;
    public final wz0 n0;

    public mo7(wz0 wz0Var, Context context, iwb iwbVar, byte b) {
        super(iwbVar, context, true);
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
                po7 po7Var = (po7) wz0Var;
                if (po7Var.e2 != 0.0f) {
                    z = false;
                }
                po7Var.e2 = f;
                if (z) {
                    po7Var.f2 = new si2(po7Var, (byte) 2);
                    po7Var.U0(false);
                }
                return f;
            default:
                ikc ikcVar = (ikc) wz0Var;
                if (ikcVar.j2 != 0.0f) {
                    z = false;
                }
                ikcVar.j2 = f;
                if (z) {
                    ikcVar.k2 = new si2(ikcVar, (byte) 4);
                    ikcVar.Z0(false);
                }
                return f;
        }
    }
}
