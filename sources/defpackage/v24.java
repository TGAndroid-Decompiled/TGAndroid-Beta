package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class v24 extends yb5 {
    public final m54 Q;

    public v24(m54 m54Var) {
        super(5);
        this.Q = m54Var;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
        int n0 = super.n0(i, yj2Var, yg9Var);
        m54 m54Var = this.Q;
        if (n0 != 0 && m54Var.E0.getScrollState() == 1) {
            m54Var.Y1 = false;
            m54Var.Z();
        }
        if (m54Var.U0 == null) {
            f34 f34Var = new f34(m54Var, m54Var.d1, m54Var.u1.a(), m54Var.u1.f(), (byte) 0);
            m54Var.U0 = f34Var;
            f34Var.a();
        }
        m54Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        try {
            nb6 nb6Var = new nb6(recyclerView.getContext(), 2);
            nb6Var.a = i;
            v0(nb6Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
