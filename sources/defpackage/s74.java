package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class s74 extends m94 {
    public final n94 d;

    public s74(n94 n94Var) {
        super(n94Var, 1);
        this.d = n94Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        n94 n94Var = this.d;
        p74 p74Var = n94Var.U;
        n94Var.U(p74Var.H0());
        super.b(recyclerView, i, i2);
        n84 n84Var = n94Var.W;
        if (n84Var != null && n94Var.T.getAdapter() == n84Var) {
            n84 n84Var2 = n84Var.y.a;
            if (!n84Var2.J.c0.J && !n84Var2.I) {
                if (p74Var.M0() + 20 > n84Var.b()) {
                    m84 m84Var = n84Var.y;
                    Objects.requireNonNull(m84Var);
                    cn.g3(new b24(m84Var, (byte) 11));
                }
            }
        }
    }
}
