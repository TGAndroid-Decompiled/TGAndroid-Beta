package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class c34 extends x44 {
    public final y44 d;

    public c34(y44 y44Var) {
        super(y44Var, 1);
        this.d = y44Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y44 y44Var = this.d;
        z24 z24Var = y44Var.R;
        y44Var.V(z24Var.H0());
        super.b(recyclerView, i, i2);
        y34 y34Var = y44Var.T;
        if (y34Var != null && y44Var.Q.getAdapter() == y34Var) {
            y34 y34Var2 = y34Var.y.a;
            if (!y34Var2.G.W.G && !y34Var2.F) {
                if (z24Var.M0() + 20 > y34Var.b()) {
                    x34 x34Var = y34Var.y;
                    Objects.requireNonNull(x34Var);
                    am.f3(new fy3(x34Var, (byte) 7));
                }
            }
        }
    }
}
