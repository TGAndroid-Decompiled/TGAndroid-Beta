package defpackage;
public final class r34 extends yp {
    public final p54 c;

    public r34(p54 p54Var) {
        this.c = p54Var;
    }

    @Override
    public final int i(int i) {
        p54 p54Var = this.c;
        z34 z34Var = p54Var.S;
        q34 q34Var = p54Var.R;
        lg9 adapter = p54Var.Q.getAdapter();
        p44 p44Var = p54Var.T;
        if (adapter == p44Var) {
            int d = p44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return q34Var.J;
            }
        } else if ((p54Var.e0 && i == 0) || i == z34Var.d || i == z34Var.c || i == z34Var.f || z34Var.r.indexOfKey(i) >= 0 || z34Var.w.indexOfKey(i) >= 0) {
            return q34Var.J;
        }
        return 1;
    }
}
