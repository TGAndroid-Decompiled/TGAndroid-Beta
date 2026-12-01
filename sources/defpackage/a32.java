package defpackage;
public final class a32 implements xt3 {
    public final byte a;
    public final float b;
    public final Object c;

    public a32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                d32 d32Var = (d32) obj;
                d32Var.w = null;
                if (!z) {
                    d32Var.f = f3;
                    d32Var.c();
                    return;
                }
                d32Var.h = f3;
                return;
            case 1:
                xv9 xv9Var = (xv9) obj;
                yv9 yv9Var = xv9Var.P;
                if (yv9Var.l0 == uuaVar) {
                    yv9Var.l0 = null;
                    if (!z) {
                        xv9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                vgb vgbVar = (vgb) obj;
                if (!z) {
                    vgbVar.N0.setTranslationY(f3);
                    vgbVar.N0.L = false;
                    vgbVar.p2 = null;
                    vgbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
