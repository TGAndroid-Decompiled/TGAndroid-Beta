package defpackage;
public final class o32 implements su3 {
    public final byte a;
    public final float b;
    public final Object c;

    public o32(Object obj, float f, byte b) {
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
                r32 r32Var = (r32) obj;
                r32Var.w = null;
                if (!z) {
                    r32Var.f = f3;
                    r32Var.c();
                    return;
                }
                r32Var.h = f3;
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
