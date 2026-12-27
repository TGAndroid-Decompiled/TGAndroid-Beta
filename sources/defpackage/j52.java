package defpackage;
public final class j52 implements fz3 {
    public final byte a;
    public final float b;
    public final Object c;

    public j52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                m52 m52Var = (m52) obj;
                m52Var.w = null;
                if (!z) {
                    m52Var.f = f3;
                    m52Var.c();
                    return;
                }
                m52Var.h = f3;
                return;
            case 1:
                x8a x8aVar = (x8a) obj;
                y8a y8aVar = x8aVar.S;
                if (y8aVar.o0 == z8bVar) {
                    y8aVar.o0 = null;
                    if (!z) {
                        x8aVar.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                lvb lvbVar = (lvb) obj;
                if (!z) {
                    lvbVar.Q0.setTranslationY(f3);
                    lvbVar.Q0.O = false;
                    lvbVar.s2 = null;
                    lvbVar.t2 = null;
                    return;
                }
                return;
        }
    }
}
