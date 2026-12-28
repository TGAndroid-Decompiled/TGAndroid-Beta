package defpackage;
public final class l32 implements ew3 {
    public final byte a;
    public final float b;
    public final Object c;

    public l32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                o32 o32Var = (o32) obj;
                o32Var.w = null;
                if (!z) {
                    o32Var.f = f3;
                    o32Var.c();
                    return;
                }
                o32Var.h = f3;
                return;
            case 1:
                jz9 jz9Var = (jz9) obj;
                kz9 kz9Var = jz9Var.S;
                if (kz9Var.o0 == xxaVar) {
                    kz9Var.o0 = null;
                    if (!z) {
                        jz9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                xjb xjbVar = (xjb) obj;
                if (!z) {
                    xjbVar.Q0.setTranslationY(f3);
                    xjbVar.Q0.O = false;
                    xjbVar.s2 = null;
                    xjbVar.t2 = null;
                    return;
                }
                return;
        }
    }
}
