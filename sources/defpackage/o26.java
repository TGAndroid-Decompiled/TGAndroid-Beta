package defpackage;
public final class o26 extends m26 {
    public final w26 e;
    public final p26 f;
    public final ti2 h;
    public final Object n;

    public o26(w26 w26Var, p26 p26Var, ti2 ti2Var, Object obj) {
        this.e = w26Var;
        this.f = p26Var;
        this.h = ti2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ti2 ti2Var = this.h;
        ti2 E = w26.E(ti2Var);
        w26 w26Var = this.e;
        p26 p26Var = this.f;
        Object obj = this.n;
        if (E == null || !w26Var.O(p26Var, E, obj)) {
            p26Var.a.c(new fe6(2), 2);
            ti2 E2 = w26.E(ti2Var);
            if (E2 != null && w26Var.O(p26Var, E2, obj)) {
                return;
            }
            w26Var.f(w26Var.p(p26Var, obj));
        }
    }
}
