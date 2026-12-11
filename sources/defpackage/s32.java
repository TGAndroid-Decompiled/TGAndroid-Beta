package defpackage;
public final class s32 implements zu3 {
    public final byte a;
    public final float b;
    public final Object c;

    public s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                v32Var.w = null;
                if (!z) {
                    v32Var.f = f3;
                    v32Var.c();
                    return;
                }
                v32Var.h = f3;
                return;
            case 1:
                ty9 ty9Var = (ty9) obj;
                uy9 uy9Var = ty9Var.P;
                if (uy9Var.l0 == zxaVar) {
                    uy9Var.l0 = null;
                    if (!z) {
                        ty9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                bkb bkbVar = (bkb) obj;
                if (!z) {
                    bkbVar.N0.setTranslationY(f3);
                    bkbVar.N0.L = false;
                    bkbVar.p2 = null;
                    bkbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
