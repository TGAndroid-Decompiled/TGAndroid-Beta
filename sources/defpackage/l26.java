package defpackage;
public final class l26 extends j26 {
    public final t26 e;
    public final m26 f;
    public final ij2 h;
    public final Object n;

    public l26(t26 t26Var, m26 m26Var, ij2 ij2Var, Object obj) {
        this.e = t26Var;
        this.f = m26Var;
        this.h = ij2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ij2 ij2Var = this.h;
        ij2 E = t26.E(ij2Var);
        t26 t26Var = this.e;
        m26 m26Var = this.f;
        Object obj = this.n;
        if (E == null || !t26Var.O(m26Var, E, obj)) {
            m26Var.a.c(new le6(2), 2);
            ij2 E2 = t26.E(ij2Var);
            if (E2 != null && t26Var.O(m26Var, E2, obj)) {
                return;
            }
            t26Var.f(t26Var.p(m26Var, obj));
        }
    }
}
