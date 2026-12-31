package defpackage;
public final class e22 implements te, k22, qx4 {
    public final m22 a;

    public e22(m22 m22Var) {
        this.a = m22Var;
    }

    @Override
    public final void d(boolean z) {
        m22 m22Var = this.a;
        if (!m22Var.c0()) {
            m22Var.a0.d(0.0f);
        }
    }

    @Override
    public final Object k(Object obj) {
        boolean z;
        Void r1 = (Void) obj;
        if (this.a.d.B2.getKeyboardHeight() >= pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.d.dismiss();
    }
}
