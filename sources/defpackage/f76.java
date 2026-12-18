package defpackage;
public final class f76 extends d76 {
    public final n76 e;
    public final g76 f;
    public final lk2 h;
    public final Object n;

    public f76(n76 n76Var, g76 g76Var, lk2 lk2Var, Object obj) {
        this.e = n76Var;
        this.f = g76Var;
        this.h = lk2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        lk2 lk2Var = this.h;
        lk2 E = n76.E(lk2Var);
        n76 n76Var = this.e;
        g76 g76Var = this.f;
        Object obj = this.n;
        if (E == null || !n76Var.O(g76Var, E, obj)) {
            g76Var.a.c(new dj6(2), 2);
            lk2 E2 = n76.E(lk2Var);
            if (E2 != null && n76Var.O(g76Var, E2, obj)) {
                return;
            }
            n76Var.f(n76Var.p(g76Var, obj));
        }
    }
}
