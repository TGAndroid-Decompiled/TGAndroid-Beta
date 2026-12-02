package defpackage;
public final class hz5 extends fz5 {
    public final pz5 e;
    public final iz5 f;
    public final ni2 h;
    public final Object n;

    public hz5(pz5 pz5Var, iz5 iz5Var, ni2 ni2Var, Object obj) {
        this.e = pz5Var;
        this.f = iz5Var;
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
        ni2 E = pz5.E(ni2Var);
        pz5 pz5Var = this.e;
        iz5 iz5Var = this.f;
        Object obj = this.n;
        if (E == null || !pz5Var.O(iz5Var, E, obj)) {
            iz5Var.a.c(new eb6(2), 2);
            ni2 E2 = pz5.E(ni2Var);
            if (E2 != null && pz5Var.O(iz5Var, E2, obj)) {
                return;
            }
            pz5Var.f(pz5Var.p(iz5Var, obj));
        }
    }
}
