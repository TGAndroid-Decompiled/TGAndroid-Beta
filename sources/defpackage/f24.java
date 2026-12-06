package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f24 extends ba5 {
    public final w44 Q;

    public f24(w44 w44Var) {
        super(5);
        this.Q = w44Var;
    }

    @Override
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        int n0 = super.n0(i, ij2Var, bf9Var);
        w44 w44Var = this.Q;
        if (n0 != 0 && w44Var.E0.getScrollState() == 1) {
            w44Var.Y1 = false;
            w44Var.Z();
        }
        if (w44Var.U0 == null) {
            p24 p24Var = new p24(w44Var, w44Var.d1, w44Var.u1.a(), w44Var.u1.f(), (byte) 0);
            w44Var.U0 = p24Var;
            p24Var.a();
        }
        w44Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        try {
            n96 n96Var = new n96(recyclerView.getContext(), 2);
            n96Var.a = i;
            v0(n96Var);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
