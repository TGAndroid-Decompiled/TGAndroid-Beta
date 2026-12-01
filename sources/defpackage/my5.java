package defpackage;
public final class my5 extends ky5 {
    public final uy5 e;
    public final ny5 f;
    public final ai2 h;
    public final Object n;

    public my5(uy5 uy5Var, ny5 ny5Var, ai2 ai2Var, Object obj) {
        this.e = uy5Var;
        this.f = ny5Var;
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
        ai2 E = uy5.E(ai2Var);
        uy5 uy5Var = this.e;
        ny5 ny5Var = this.f;
        Object obj = this.n;
        if (E == null || !uy5Var.O(ny5Var, E, obj)) {
            ny5Var.a.c(new ka6(2), 2);
            ai2 E2 = uy5.E(ai2Var);
            if (E2 != null && uy5Var.O(ny5Var, E2, obj)) {
                return;
            }
            uy5Var.f(uy5Var.p(ny5Var, obj));
        }
    }
}
