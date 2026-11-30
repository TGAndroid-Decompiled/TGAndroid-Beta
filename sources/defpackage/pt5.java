package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pt5 extends da9 {
    public final a66 a;
    public final bu5 b;

    public pt5(bu5 bu5Var, a66 a66Var) {
        this.b = bu5Var;
        this.a = a66Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bu5 bu5Var = this.b;
        bu5Var.J0();
        if (bu5Var.L1 && !bu5Var.K1) {
            if (bu5Var.M1 - this.a.M0() < 10) {
                bu5Var.F0();
            }
        }
    }
}
