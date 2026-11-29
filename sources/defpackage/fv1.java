package defpackage;
public final class fv1 extends l11 {
    public final bd2 d;
    public final jv1 e;

    public fv1(jv1 jv1Var, bd2 bd2Var) {
        this.e = jv1Var;
        this.d = bd2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            hm.d3(new zp1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        zv1 zv1Var = this.e.a;
        bd2 bd2Var = this.d;
        zv1Var.oc = bd2Var.getMessageObject().e1();
        zv1Var.pc = 2;
        zv1Var.qc = null;
        bd2Var.invalidate();
    }
}
