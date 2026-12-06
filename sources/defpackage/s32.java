package defpackage;
public final class s32 implements xu3 {
    public final byte a;
    public final float b;
    public final Object c;

    public s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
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
                gy9 gy9Var = (gy9) obj;
                hy9 hy9Var = gy9Var.P;
                if (hy9Var.l0 == jxaVar) {
                    hy9Var.l0 = null;
                    if (!z) {
                        gy9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                kjb kjbVar = (kjb) obj;
                if (!z) {
                    kjbVar.N0.setTranslationY(f3);
                    kjbVar.N0.L = false;
                    kjbVar.p2 = null;
                    kjbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
