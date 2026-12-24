package defpackage;

import android.content.Context;
public final class dq7 extends l61 {
    public final byte m0;
    public final sz0 n0;

    public dq7(sz0 sz0Var, Context context, k0c k0cVar, byte b) {
        super(k0cVar, context, true);
        this.m0 = b;
        this.n0 = sz0Var;
    }

    @Override
    public final float b(float f, float f2) {
        byte b = this.m0;
        boolean z = true;
        sz0 sz0Var = this.n0;
        switch (b) {
            case 0:
                gq7 gq7Var = (gq7) sz0Var;
                if (gq7Var.e2 != 0.0f) {
                    z = false;
                }
                gq7Var.e2 = f;
                if (z) {
                    gq7Var.f2 = new ej2(gq7Var, (byte) 2);
                    gq7Var.V0(false);
                }
                return f;
            default:
                toc tocVar = (toc) sz0Var;
                if (tocVar.j2 != 0.0f) {
                    z = false;
                }
                tocVar.j2 = f;
                if (z) {
                    tocVar.k2 = new ej2(tocVar, (byte) 4);
                    tocVar.a1(false);
                }
                return f;
        }
    }
}
