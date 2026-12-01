package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class g14 extends s85 {
    public final x34 Q;

    public g14(x34 x34Var) {
        super(5);
        this.Q = x34Var;
    }

    @Override
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        int n0 = super.n0(i, qi2Var, vc9Var);
        x34 x34Var = this.Q;
        if (n0 != 0 && x34Var.E0.getScrollState() == 1) {
            x34Var.Y1 = false;
            x34Var.Z();
        }
        if (x34Var.U0 == null) {
            q14 q14Var = new q14(x34Var, x34Var.d1, x34Var.u1.a(), x34Var.u1.f(), (byte) 0);
            x34Var.U0 = q14Var;
            q14Var.a();
        }
        x34Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        try {
            d86 d86Var = new d86(recyclerView.getContext(), 2);
            d86Var.a = i;
            v0(d86Var);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
