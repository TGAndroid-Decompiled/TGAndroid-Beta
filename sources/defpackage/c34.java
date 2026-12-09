package defpackage;
public final class c34 extends xp {
    public final a54 c;

    public c34(a54 a54Var) {
        this.c = a54Var;
    }

    @Override
    public final int i(int i) {
        a54 a54Var = this.c;
        k34 k34Var = a54Var.S;
        b34 b34Var = a54Var.R;
        mf9 adapter = a54Var.Q.getAdapter();
        a44 a44Var = a54Var.T;
        if (adapter == a44Var) {
            int d = a44Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return b34Var.J;
            }
        } else if ((a54Var.e0 && i == 0) || i == k34Var.d || i == k34Var.c || i == k34Var.f || k34Var.r.indexOfKey(i) >= 0 || k34Var.w.indexOfKey(i) >= 0) {
            return b34Var.J;
        }
        return 1;
    }
}
