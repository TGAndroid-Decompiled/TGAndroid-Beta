package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class p74 extends wh5 {
    public final n94 Q;

    public p74(n94 n94Var) {
        super(8);
        this.Q = n94Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        try {
            d34 d34Var = new d34((byte) 2, recyclerView.getContext(), this);
            d34Var.a = i;
            v0(d34Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
