package defpackage;
public final class s74 extends zq {
    public final p94 c;

    public s74(p94 p94Var) {
        this.c = p94Var;
    }

    @Override
    public final int i(int i) {
        p94 p94Var = this.c;
        a84 a84Var = p94Var.V;
        r74 r74Var = p94Var.U;
        zo9 adapter = p94Var.T.getAdapter();
        p84 p84Var = p94Var.W;
        if (adapter == p84Var) {
            int d = p84Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return r74Var.J;
            }
        } else if ((p94Var.h0 && i == 0) || i == a84Var.d || i == a84Var.c || i == a84Var.f || a84Var.r.indexOfKey(i) >= 0 || a84Var.w.indexOfKey(i) >= 0) {
            return r74Var.J;
        }
        return 1;
    }
}
