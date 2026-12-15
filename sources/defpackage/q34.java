package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class q34 extends l54 {
    public final m54 d;

    public q34(m54 m54Var) {
        super(m54Var, 1);
        this.d = m54Var;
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
        m54 m54Var = this.d;
        n34 n34Var = m54Var.R;
        m54Var.V(n34Var.H0());
        super.b(recyclerView, i, i2);
        m44 m44Var = m54Var.T;
        if (m44Var != null && m54Var.Q.getAdapter() == m44Var) {
            m44 m44Var2 = m44Var.y.a;
            if (!m44Var2.G.W.G && !m44Var2.F) {
                if (n34Var.M0() + 20 > m44Var.b()) {
                    l44 l44Var = m44Var.y;
                    Objects.requireNonNull(l44Var);
                    bm.f3(new ty3(l44Var, (byte) 7));
                }
            }
        }
    }
}
