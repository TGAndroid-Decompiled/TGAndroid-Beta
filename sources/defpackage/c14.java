package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class c14 extends m75 {
    public final t34 Q;

    public c14(t34 t34Var) {
        super(5);
        this.Q = t34Var;
    }

    @Override
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int n0 = super.n0(i, vi2Var, ua9Var);
        t34 t34Var = this.Q;
        if (n0 != 0 && t34Var.E0.getScrollState() == 1) {
            t34Var.Y1 = false;
            t34Var.Z();
        }
        if (t34Var.U0 == null) {
            m14 m14Var = new m14(t34Var, t34Var.d1, t34Var.u1.a(), t34Var.u1.f(), (byte) 0);
            t34Var.U0 = m14Var;
            m14Var.a();
        }
        t34Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        try {
            x66 x66Var = new x66(recyclerView.getContext(), 2);
            x66Var.a = i;
            v0(x66Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
