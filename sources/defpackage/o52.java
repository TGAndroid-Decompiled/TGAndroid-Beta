package defpackage;
public final class o52 implements jz3 {
    public final byte a;
    public final float b;
    public final Object c;

    public o52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r52 r52Var = (r52) obj;
                r52Var.w = null;
                if (!z) {
                    r52Var.f = f3;
                    r52Var.c();
                    return;
                }
                r52Var.h = f3;
                return;
            case 1:
                e8a e8aVar = (e8a) obj;
                f8a f8aVar = e8aVar.S;
                if (f8aVar.o0 == h8bVar) {
                    f8aVar.o0 = null;
                    if (!z) {
                        e8aVar.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                uub uubVar = (uub) obj;
                if (!z) {
                    uubVar.Q0.setTranslationY(f3);
                    uubVar.Q0.O = false;
                    uubVar.s2 = null;
                    uubVar.t2 = null;
                    return;
                }
                return;
        }
    }
}
