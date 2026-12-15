package defpackage;
public final class q34 extends yp {
    public final o54 c;

    public q34(o54 o54Var) {
        this.c = o54Var;
    }

    @Override
    public final int i(int i) {
        o54 o54Var = this.c;
        y34 y34Var = o54Var.S;
        p34 p34Var = o54Var.R;
        ig9 adapter = o54Var.Q.getAdapter();
        o44 o44Var = o54Var.T;
        if (adapter == o44Var) {
            int d = o44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return p34Var.J;
            }
        } else if ((o54Var.e0 && i == 0) || i == y34Var.d || i == y34Var.c || i == y34Var.f || y34Var.r.indexOfKey(i) >= 0 || y34Var.w.indexOfKey(i) >= 0) {
            return p34Var.J;
        }
        return 1;
    }
}
