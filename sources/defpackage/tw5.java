package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tw5 extends ke9 {
    public final g96 a;
    public final gx5 b;

    public tw5(gx5 gx5Var, g96 g96Var) {
        this.b = gx5Var;
        this.a = g96Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gx5 gx5Var = this.b;
        gx5Var.D0();
        if (gx5Var.H1 && !gx5Var.G1) {
            if (gx5Var.I1 - this.a.M0() < 10) {
                gx5Var.z0();
            }
        }
    }
}
