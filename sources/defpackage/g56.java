package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class g56 extends fp9 {
    public final xh6 a;
    public final s56 b;

    public g56(s56 s56Var, xh6 xh6Var) {
        this.b = s56Var;
        this.a = xh6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s56 s56Var = this.b;
        s56Var.E0();
        if (s56Var.K1 && !s56Var.J1) {
            if (s56Var.L1 - this.a.M0() < 10) {
                s56Var.A0();
            }
        }
    }
}
