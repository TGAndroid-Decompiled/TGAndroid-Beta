package defpackage;
public final class v16 extends t16 {
    public final d26 e;
    public final w16 f;
    public final ij2 h;
    public final Object n;

    public v16(d26 d26Var, w16 w16Var, ij2 ij2Var, Object obj) {
        this.e = d26Var;
        this.f = w16Var;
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
        ij2 E = d26.E(ij2Var);
        d26 d26Var = this.e;
        w16 w16Var = this.f;
        Object obj = this.n;
        if (E == null || !d26Var.O(w16Var, E, obj)) {
            w16Var.a.c(new ud6(2), 2);
            ij2 E2 = d26.E(ij2Var);
            if (E2 != null && d26Var.O(w16Var, E2, obj)) {
                return;
            }
            d26Var.f(d26Var.p(w16Var, obj));
        }
    }
}
