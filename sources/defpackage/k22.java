package defpackage;
public final class k22 implements zs3 {
    public final byte a;
    public final float b;
    public final Object c;

    public k22(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                n22 n22Var = (n22) obj;
                n22Var.w = null;
                if (!z) {
                    n22Var.f = f3;
                    n22Var.c();
                    return;
                }
                n22Var.h = f3;
                return;
            case 1:
                nt9 nt9Var = (nt9) obj;
                ot9 ot9Var = nt9Var.P;
                if (ot9Var.l0 == hsaVar) {
                    ot9Var.l0 = null;
                    if (!z) {
                        nt9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                jeb jebVar = (jeb) obj;
                if (!z) {
                    jebVar.N0.setTranslationY(f3);
                    jebVar.N0.L = false;
                    jebVar.p2 = null;
                    jebVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
