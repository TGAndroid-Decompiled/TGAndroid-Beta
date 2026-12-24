package defpackage;
public final class q34 extends yp {
    public final n54 c;

    public q34(n54 n54Var) {
        this.c = n54Var;
    }

    @Override
    public final int i(int i) {
        n54 n54Var = this.c;
        y34 y34Var = n54Var.S;
        p34 p34Var = n54Var.R;
        gi9 adapter = n54Var.Q.getAdapter();
        n44 n44Var = n54Var.T;
        if (adapter == n44Var) {
            int d = n44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return p34Var.J;
            }
        } else if ((n54Var.e0 && i == 0) || i == y34Var.d || i == y34Var.c || i == y34Var.f || y34Var.r.indexOfKey(i) >= 0 || y34Var.w.indexOfKey(i) >= 0) {
            return p34Var.J;
        }
        return 1;
    }
}
