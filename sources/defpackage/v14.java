package defpackage;
public final class v14 extends yp {
    public final t34 c;

    public v14(t34 t34Var) {
        this.c = t34Var;
    }

    @Override
    public final int i(int i) {
        t34 t34Var = this.c;
        d24 d24Var = t34Var.S;
        u14 u14Var = t34Var.R;
        aa9 adapter = t34Var.Q.getAdapter();
        t24 t24Var = t34Var.T;
        if (adapter == t24Var) {
            int d = t24Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return u14Var.J;
            }
        } else if ((t34Var.e0 && i == 0) || i == d24Var.d || i == d24Var.c || i == d24Var.f || d24Var.r.indexOfKey(i) >= 0 || d24Var.w.indexOfKey(i) >= 0) {
            return u14Var.J;
        }
        return 1;
    }
}
