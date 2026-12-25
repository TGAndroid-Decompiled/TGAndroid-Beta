package defpackage;
public final class cx1 extends j31 {
    public final dg2 d;
    public final gx1 e;

    public cx1(gx1 gx1Var, dg2 dg2Var) {
        this.e = gx1Var;
        this.d = dg2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            cn.h3(new zr1(this.e.a, (byte) 9), 250L);
        }
    }

    @Override
    public final void d() {
        wx1 wx1Var = this.e.a;
        dg2 dg2Var = this.d;
        wx1Var.Fc = dg2Var.getMessageObject().i1();
        wx1Var.Gc = 2;
        wx1Var.Hc = null;
        dg2Var.invalidate();
    }
}
