package defpackage;
public final class dz5 extends bz5 {
    public final lz5 e;
    public final ez5 f;
    public final gh2 h;
    public final Object n;

    public dz5(lz5 lz5Var, ez5 ez5Var, gh2 gh2Var, Object obj) {
        this.e = lz5Var;
        this.f = ez5Var;
        this.h = gh2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        gh2 gh2Var = this.h;
        gh2 E = lz5.E(gh2Var);
        lz5 lz5Var = this.e;
        ez5 ez5Var = this.f;
        Object obj = this.n;
        if (E == null || !lz5Var.O(ez5Var, E, obj)) {
            ez5Var.a.c(new ra6(2), 2);
            gh2 E2 = lz5.E(gh2Var);
            if (E2 != null && lz5Var.O(ez5Var, E2, obj)) {
                return;
            }
            lz5Var.f(lz5Var.p(ez5Var, obj));
        }
    }
}
