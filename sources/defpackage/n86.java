package defpackage;
public final class n86 extends l86 {
    public final v86 e;
    public final o86 f;
    public final ol2 h;
    public final Object n;

    public n86(v86 v86Var, o86 o86Var, ol2 ol2Var, Object obj) {
        this.e = v86Var;
        this.f = o86Var;
        this.h = ol2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        ol2 ol2Var = this.h;
        ol2 E = v86.E(ol2Var);
        v86 v86Var = this.e;
        o86 o86Var = this.f;
        Object obj = this.n;
        if (E == null || !v86Var.O(o86Var, E, obj)) {
            o86Var.a.c(new mk6(2), 2);
            ol2 E2 = v86.E(ol2Var);
            if (E2 != null && v86Var.O(o86Var, E2, obj)) {
                return;
            }
            v86Var.f(v86Var.p(o86Var, obj));
        }
    }
}
