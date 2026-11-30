package defpackage;
public final class c14 extends yo {
    public final a34 c;

    public c14(a34 a34Var) {
        this.c = a34Var;
    }

    @Override
    public final int i(int i) {
        a34 a34Var = this.c;
        k14 k14Var = a34Var.S;
        b14 b14Var = a34Var.R;
        xa9 adapter = a34Var.Q.getAdapter();
        a24 a24Var = a34Var.T;
        if (adapter == a24Var) {
            int d = a24Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return b14Var.J;
            }
        } else if ((a34Var.e0 && i == 0) || i == k14Var.d || i == k14Var.c || i == k14Var.f || k14Var.r.indexOfKey(i) >= 0 || k14Var.w.indexOfKey(i) >= 0) {
            return b14Var.J;
        }
        return 1;
    }
}
