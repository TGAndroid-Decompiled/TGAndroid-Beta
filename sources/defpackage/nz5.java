package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nz5 extends si9 {
    public final cc6 a;
    public final a06 b;

    public nz5(a06 a06Var, cc6 cc6Var) {
        this.b = a06Var;
        this.a = cc6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a06 a06Var = this.b;
        a06Var.E0();
        if (a06Var.H1 && !a06Var.G1) {
            if (a06Var.I1 - this.a.M0() < 10) {
                a06Var.A0();
            }
        }
    }
}
