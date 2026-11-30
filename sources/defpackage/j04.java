package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class j04 extends u75 {
    public final a34 Q;

    public j04(a34 a34Var) {
        super(5);
        this.Q = a34Var;
    }

    @Override
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        int n0 = super.n0(i, xh2Var, rb9Var);
        a34 a34Var = this.Q;
        if (n0 != 0 && a34Var.E0.getScrollState() == 1) {
            a34Var.Y1 = false;
            a34Var.Z();
        }
        if (a34Var.U0 == null) {
            t04 t04Var = new t04(a34Var, a34Var.d1, a34Var.u1.a(), a34Var.u1.f(), (byte) 0);
            a34Var.U0 = t04Var;
            t04Var.a();
        }
        a34Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        try {
            g76 g76Var = new g76(recyclerView.getContext(), 2);
            g76Var.a = i;
            v0(g76Var);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
