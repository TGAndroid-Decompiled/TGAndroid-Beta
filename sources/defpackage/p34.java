package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class p34 extends ac5 {
    public final o54 Q;

    public p34(o54 o54Var) {
        super(8);
        this.Q = o54Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        try {
            cz3 cz3Var = new cz3((byte) 2, recyclerView.getContext(), this);
            cz3Var.a = i;
            v0(cz3Var);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
