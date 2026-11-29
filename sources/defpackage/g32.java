package defpackage;
public final class g32 implements yt3 {
    public final byte a;
    public final float b;
    public final Object c;

    public g32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                j32 j32Var = (j32) obj;
                j32Var.w = null;
                if (!z) {
                    j32Var.f = f3;
                    j32Var.c();
                    return;
                }
                j32Var.h = f3;
                return;
            case 1:
                vt9 vt9Var = (vt9) obj;
                wt9 wt9Var = vt9Var.P;
                if (wt9Var.l0 == qsaVar) {
                    wt9Var.l0 = null;
                    if (!z) {
                        vt9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                seb sebVar = (seb) obj;
                if (!z) {
                    sebVar.N0.setTranslationY(f3);
                    sebVar.N0.L = false;
                    sebVar.p2 = null;
                    sebVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
