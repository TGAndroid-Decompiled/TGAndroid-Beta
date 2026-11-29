package defpackage;
public final class gx5 extends ex5 {
    public final ox5 e;
    public final hx5 f;
    public final fi2 h;
    public final Object n;

    public gx5(ox5 ox5Var, hx5 hx5Var, fi2 fi2Var, Object obj) {
        this.e = ox5Var;
        this.f = hx5Var;
        this.h = fi2Var;
        this.n = obj;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        fi2 fi2Var = this.h;
        fi2 E = ox5.E(fi2Var);
        ox5 ox5Var = this.e;
        hx5 hx5Var = this.f;
        Object obj = this.n;
        if (E == null || !ox5Var.O(hx5Var, E, obj)) {
            hx5Var.a.c(new e96(2), 2);
            fi2 E2 = ox5.E(fi2Var);
            if (E2 != null && ox5Var.O(hx5Var, E2, obj)) {
                return;
            }
            ox5Var.f(ox5Var.p(hx5Var, obj));
        }
    }
}
