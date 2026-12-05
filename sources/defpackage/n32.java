package defpackage;
public final class n32 implements tu3 {
    public final byte a;
    public final float b;
    public final Object c;

    public n32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override
    public final void a(axa axaVar, boolean z, float f, float f2) {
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
                vx9 vx9Var = (vx9) obj;
                wx9 wx9Var = vx9Var.P;
                if (wx9Var.l0 == axaVar) {
                    wx9Var.l0 = null;
                    if (!z) {
                        vx9Var.k(f3);
                        return;
                    }
                    return;
                }
                return;
            default:
                bjb bjbVar = (bjb) obj;
                if (!z) {
                    bjbVar.N0.setTranslationY(f3);
                    bjbVar.N0.L = false;
                    bjbVar.p2 = null;
                    bjbVar.q2 = null;
                    return;
                }
                return;
        }
    }
}
