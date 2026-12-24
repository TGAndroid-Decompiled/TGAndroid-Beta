package defpackage;
public final class ex1 extends l31 {
    public final eg2 d;
    public final ix1 e;

    public ex1(ix1 ix1Var, eg2 eg2Var) {
        this.e = ix1Var;
        this.d = eg2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            cn.h3(new bs1(this.e.a, (byte) 9), 250L);
        }
    }

    @Override
    public final void d() {
        yx1 yx1Var = this.e.a;
        eg2 eg2Var = this.d;
        yx1Var.Fc = eg2Var.getMessageObject().i1();
        yx1Var.Gc = 2;
        yx1Var.Hc = null;
        eg2Var.invalidate();
    }
}
