package defpackage;
public final class fv1 extends r11 {
    public final yd2 d;
    public final jv1 e;

    public fv1(jv1 jv1Var, yd2 yd2Var) {
        this.e = jv1Var;
        this.d = yd2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            bm.h3(new eq1(this.e.a, (byte) 9), 250L);
        }
    }

    @Override
    public final void d() {
        zv1 zv1Var = this.e.a;
        yd2 yd2Var = this.d;
        zv1Var.Ac = yd2Var.getMessageObject().i1();
        zv1Var.Bc = 2;
        zv1Var.Cc = null;
        yd2Var.invalidate();
    }
}
