package defpackage;
public final class l32 implements rv3 {
    public final byte a;
    public final float b;
    public final Object c;

    public l32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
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
                x1a x1aVar = (x1a) obj;
                y1a y1aVar = x1aVar.P;
                if (y1aVar.l0 == l1bVar) {
                    y1aVar.l0 = null;
                    if (!z) {
                        x1aVar.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                xnb xnbVar = (xnb) obj;
                if (!z) {
                    xnbVar.N0.setTranslationY(f3);
                    xnbVar.N0.L = false;
                    xnbVar.p2 = null;
                    xnbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
