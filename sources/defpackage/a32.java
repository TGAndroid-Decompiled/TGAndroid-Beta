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
    public final void a(qua quaVar, boolean z, float f, float f2) {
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
                tv9 tv9Var = (tv9) obj;
                uv9 uv9Var = tv9Var.P;
                if (uv9Var.l0 == quaVar) {
                    uv9Var.l0 = null;
                    if (!z) {
                        tv9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                rgb rgbVar = (rgb) obj;
                if (!z) {
                    rgbVar.N0.setTranslationY(f3);
                    rgbVar.N0.L = false;
                    rgbVar.p2 = null;
                    rgbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
