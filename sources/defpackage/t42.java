package defpackage;
public final class t42 implements dy3 {
    public final byte a;
    public final float b;
    public final Object c;

    public t42(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                w42 w42Var = (w42) obj;
                w42Var.w = null;
                if (!z) {
                    w42Var.f = f3;
                    w42Var.c();
                    return;
                }
                w42Var.h = f3;
                return;
            case 1:
                q7a q7aVar = (q7a) obj;
                r7a r7aVar = q7aVar.S;
                if (r7aVar.o0 == j7bVar) {
                    r7aVar.o0 = null;
                    if (!z) {
                        q7aVar.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                qtb qtbVar = (qtb) obj;
                if (!z) {
                    qtbVar.Q0.setTranslationY(f3);
                    qtbVar.Q0.O = false;
                    qtbVar.s2 = null;
                    qtbVar.t2 = null;
                    return;
                }
                return;
        }
    }
}
