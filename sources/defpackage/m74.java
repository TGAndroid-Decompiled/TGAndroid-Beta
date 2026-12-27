package defpackage;
public final class m74 extends xq {
    public final j94 c;

    public m74(j94 j94Var) {
        this.c = j94Var;
    }

    @Override
    public final int i(int i) {
        j94 j94Var = this.c;
        u74 u74Var = j94Var.V;
        l74 l74Var = j94Var.U;
        to9 adapter = j94Var.T.getAdapter();
        j84 j84Var = j94Var.W;
        if (adapter == j84Var) {
            int d = j84Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return l74Var.J;
            }
        } else if ((j94Var.h0 && i == 0) || i == u74Var.d || i == u74Var.c || i == u74Var.f || u74Var.r.indexOfKey(i) >= 0 || u74Var.w.indexOfKey(i) >= 0) {
            return l74Var.J;
        }
        return 1;
    }
}
