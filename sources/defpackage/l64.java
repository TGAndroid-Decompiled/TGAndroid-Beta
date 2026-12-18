package defpackage;
public final class l64 extends zp {
    public final i84 c;

    public l64(i84 i84Var) {
        this.c = i84Var;
    }

    @Override
    public final int i(int i) {
        i84 i84Var = this.c;
        t64 t64Var = i84Var.V;
        k64 k64Var = i84Var.U;
        gn9 adapter = i84Var.T.getAdapter();
        i74 i74Var = i84Var.W;
        if (adapter == i74Var) {
            int d = i74Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return k64Var.J;
            }
        } else if ((i84Var.h0 && i == 0) || i == t64Var.d || i == t64Var.c || i == t64Var.f || t64Var.r.indexOfKey(i) >= 0 || t64Var.w.indexOfKey(i) >= 0) {
            return k64Var.J;
        }
        return 1;
    }
}
