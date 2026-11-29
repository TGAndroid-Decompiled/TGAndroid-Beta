package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ku5 extends na9 {
    public final v66 a;
    public final wu5 b;

    public ku5(wu5 wu5Var, v66 v66Var) {
        this.b = wu5Var;
        this.a = v66Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wu5 wu5Var = this.b;
        wu5Var.J0();
        if (wu5Var.L1 && !wu5Var.K1) {
            if (wu5Var.M1 - this.a.M0() < 10) {
                wu5Var.F0();
            }
        }
    }
}
