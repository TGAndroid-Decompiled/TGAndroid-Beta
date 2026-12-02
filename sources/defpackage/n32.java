package defpackage;
public final class n32 implements ru3 {
    public final byte a;
    public final float b;
    public final Object c;

    public n32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                q32 q32Var = (q32) obj;
                q32Var.w = null;
                if (!z) {
                    q32Var.f = f3;
                    q32Var.c();
                    return;
                }
                q32Var.h = f3;
                return;
            case 1:
                nw9 nw9Var = (nw9) obj;
                ow9 ow9Var = nw9Var.P;
                if (ow9Var.l0 == nvaVar) {
                    ow9Var.l0 = null;
                    if (!z) {
                        nw9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                ohb ohbVar = (ohb) obj;
                if (!z) {
                    ohbVar.N0.setTranslationY(f3);
                    ohbVar.N0.L = false;
                    ohbVar.p2 = null;
                    ohbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
