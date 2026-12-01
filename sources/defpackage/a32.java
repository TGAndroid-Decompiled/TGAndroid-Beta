package defpackage;
public final class a32 implements yt3 {
    public final byte a;
    public final float b;
    public final Object c;

    public a32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(tua tuaVar, boolean z, float f, float f2) {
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
                wv9 wv9Var = (wv9) obj;
                xv9 xv9Var = wv9Var.P;
                if (xv9Var.l0 == tuaVar) {
                    xv9Var.l0 = null;
                    if (!z) {
                        wv9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                ugb ugbVar = (ugb) obj;
                if (!z) {
                    ugbVar.N0.setTranslationY(f3);
                    ugbVar.N0.L = false;
                    ugbVar.p2 = null;
                    ugbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
