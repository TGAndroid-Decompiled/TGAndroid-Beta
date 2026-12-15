package defpackage;
public final class s32 implements pv3 {
    public final byte a;
    public final float b;
    public final Object c;

    public s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(mza mzaVar, boolean z, float f, float f2) {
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
                b0a b0aVar = (b0a) obj;
                c0a c0aVar = b0aVar.P;
                if (c0aVar.l0 == mzaVar) {
                    c0aVar.l0 = null;
                    if (!z) {
                        b0aVar.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                ulb ulbVar = (ulb) obj;
                if (!z) {
                    ulbVar.N0.setTranslationY(f3);
                    ulbVar.N0.L = false;
                    ulbVar.p2 = null;
                    ulbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
