package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class l56 extends lo9 {
    public final bi6 a;
    public final x56 b;

    public l56(x56 x56Var, bi6 bi6Var) {
        this.b = x56Var;
        this.a = bi6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x56 x56Var = this.b;
        x56Var.E0();
        if (x56Var.K1 && !x56Var.J1) {
            if (x56Var.L1 - this.a.M0() < 10) {
                x56Var.A0();
            }
        }
    }
}
