package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class s34 extends m54 {
    public final n54 d;

    public s34(n54 n54Var) {
        super(n54Var, 1);
        this.d = n54Var;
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
        n54 n54Var = this.d;
        p34 p34Var = n54Var.R;
        n54Var.U(p34Var.H0());
        super.b(recyclerView, i, i2);
        n44 n44Var = n54Var.T;
        if (n44Var != null && n54Var.Q.getAdapter() == n44Var) {
            n44 n44Var2 = n44Var.y.a;
            if (!n44Var2.G.W.G && !n44Var2.F) {
                if (p34Var.M0() + 20 > n44Var.b()) {
                    m44 m44Var = n44Var.y;
                    Objects.requireNonNull(m44Var);
                    bm.g3(new nz3(m44Var, (byte) 5));
                }
            }
        }
    }
}
