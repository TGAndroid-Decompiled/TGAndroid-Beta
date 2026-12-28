package defpackage;
public final class n26 extends l26 {
    public final v26 e;
    public final o26 f;
    public final si2 h;
    public final Object n;

    public n26(v26 v26Var, o26 o26Var, si2 si2Var, Object obj) {
        this.e = v26Var;
        this.f = o26Var;
        this.h = si2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        si2 si2Var = this.h;
        si2 E = v26.E(si2Var);
        v26 v26Var = this.e;
        o26 o26Var = this.f;
        Object obj = this.n;
        if (E == null || !v26Var.O(o26Var, E, obj)) {
            o26Var.a.c(new be6(2), 2);
            si2 E2 = v26.E(si2Var);
            if (E2 != null && v26Var.O(o26Var, E2, obj)) {
                return;
            }
            v26Var.f(v26Var.p(o26Var, obj));
        }
    }
}
