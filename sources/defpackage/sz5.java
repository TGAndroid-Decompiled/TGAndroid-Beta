package defpackage;
public final class sz5 extends qz5 {
    public final a06 e;
    public final tz5 f;
    public final ni2 h;
    public final Object n;

    public sz5(a06 a06Var, tz5 tz5Var, ni2 ni2Var, Object obj) {
        this.e = a06Var;
        this.f = tz5Var;
        this.h = ni2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ni2 ni2Var = this.h;
        ni2 E = a06.E(ni2Var);
        a06 a06Var = this.e;
        tz5 tz5Var = this.f;
        Object obj = this.n;
        if (E == null || !a06Var.O(tz5Var, E, obj)) {
            tz5Var.a.c(new pb6(2), 2);
            ni2 E2 = a06.E(ni2Var);
            if (E2 != null && a06Var.O(tz5Var, E2, obj)) {
                return;
            }
            a06Var.f(a06Var.p(tz5Var, obj));
        }
    }
}
