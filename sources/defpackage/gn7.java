package defpackage;

import android.content.Context;
public final class gn7 extends g61 {
    public final byte m0;
    public final rz0 n0;

    public gn7(rz0 rz0Var, Context context, nvb nvbVar, byte b) {
        super(nvbVar, context, true);
        this.m0 = b;
        this.n0 = rz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        rz0 rz0Var = this.n0;
        switch (b) {
            case 0:
                in7 in7Var = (in7) rz0Var;
                if (in7Var.e2 != 0.0f) {
                    z = false;
                }
                in7Var.e2 = f;
                if (z) {
                    in7Var.f2 = new oi2(in7Var, (byte) 2);
                    in7Var.U0(false);
                }
                return f;
            default:
                pjc pjcVar = (pjc) rz0Var;
                if (pjcVar.j2 != 0.0f) {
                    z = false;
                }
                pjcVar.j2 = f;
                if (z) {
                    pjcVar.k2 = new oi2(pjcVar, (byte) 4);
                    pjcVar.Z0(false);
                }
                return f;
        }
    }
}
