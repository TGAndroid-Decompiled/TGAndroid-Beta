package defpackage;
public final class q74 extends zq {
    public final n94 c;

    public q74(n94 n94Var) {
        this.c = n94Var;
    }

    @Override
    public final int i(int i) {
        n94 n94Var = this.c;
        y74 y74Var = n94Var.V;
        p74 p74Var = n94Var.U;
        zn9 adapter = n94Var.T.getAdapter();
        n84 n84Var = n94Var.W;
        if (adapter == n84Var) {
            int d = n84Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return p74Var.J;
            }
        } else if ((n94Var.h0 && i == 0) || i == y74Var.d || i == y74Var.c || i == y74Var.f || y74Var.r.indexOfKey(i) >= 0 || y74Var.w.indexOfKey(i) >= 0) {
            return p74Var.J;
        }
        return 1;
    }
}
