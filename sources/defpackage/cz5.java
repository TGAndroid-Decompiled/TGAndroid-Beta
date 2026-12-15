package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class cz5 extends xg9 {
    public final qb6 a;
    public final oz5 b;

    public cz5(oz5 oz5Var, qb6 qb6Var) {
        this.b = oz5Var;
        this.a = qb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oz5 oz5Var = this.b;
        oz5Var.D0();
        if (oz5Var.H1 && !oz5Var.G1) {
            if (oz5Var.I1 - this.a.M0() < 10) {
                oz5Var.z0();
            }
        }
    }
}
