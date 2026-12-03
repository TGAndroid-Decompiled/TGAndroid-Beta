package defpackage;
public final class n32 implements ru3 {
    public final byte a;
    public final float b;
    public final Object c;

    public n32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                q32 q32Var = (q32) obj;
                q32Var.w = null;
                if (!z) {
                    q32Var.f = f3;
                    q32Var.c();
                    return;
                }
                q32Var.h = f3;
                return;
            case 1:
                mw9 mw9Var = (mw9) obj;
                nw9 nw9Var = mw9Var.P;
                if (nw9Var.l0 == mvaVar) {
                    nw9Var.l0 = null;
                    if (!z) {
                        mw9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                nhb nhbVar = (nhb) obj;
                if (!z) {
                    nhbVar.N0.setTranslationY(f3);
                    nhbVar.N0.L = false;
                    nhbVar.p2 = null;
                    nhbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
