package defpackage;
public final class ny5 extends ly5 {
    public final vy5 e;
    public final oy5 f;
    public final ai2 h;
    public final Object n;

    public ny5(vy5 vy5Var, oy5 oy5Var, ai2 ai2Var, Object obj) {
        this.e = vy5Var;
        this.f = oy5Var;
        this.h = ai2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ai2 ai2Var = this.h;
        ai2 E = vy5.E(ai2Var);
        vy5 vy5Var = this.e;
        oy5 oy5Var = this.f;
        Object obj = this.n;
        if (E == null || !vy5Var.O(oy5Var, E, obj)) {
            oy5Var.a.c(new ka6(2), 2);
            ai2 E2 = vy5.E(ai2Var);
            if (E2 != null && vy5Var.O(oy5Var, E2, obj)) {
                return;
            }
            vy5Var.f(vy5Var.p(oy5Var, obj));
        }
    }
}
