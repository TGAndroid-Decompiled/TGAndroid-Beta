package defpackage;
public final class a34 extends xp {
    public final y44 c;

    public a34(y44 y44Var) {
        this.c = y44Var;
    }

    @Override
    public final int i(int i) {
        y44 y44Var = this.c;
        i34 i34Var = y44Var.S;
        z24 z24Var = y44Var.R;
        df9 adapter = y44Var.Q.getAdapter();
        y34 y34Var = y44Var.T;
        if (adapter == y34Var) {
            int d = y34Var.d(i);
            if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                return z24Var.J;
            }
        } else if ((y44Var.e0 && i == 0) || i == i34Var.d || i == i34Var.c || i == i34Var.f || i34Var.r.indexOfKey(i) >= 0 || i34Var.w.indexOfKey(i) >= 0) {
            return z24Var.J;
        }
        return 1;
    }
}
