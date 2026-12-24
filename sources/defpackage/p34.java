package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class p34 extends jc5 {
    public final n54 Q;

    public p34(n54 n54Var) {
        super(8);
        this.Q = n54Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        try {
            dz3 dz3Var = new dz3((byte) 2, recyclerView.getContext(), this);
            dz3Var.a = i;
            v0(dz3Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
