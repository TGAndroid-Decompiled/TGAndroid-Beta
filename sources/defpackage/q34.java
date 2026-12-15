package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class q34 extends bc5 {
    public final p54 Q;

    public q34(p54 p54Var) {
        super(8);
        this.Q = p54Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        try {
            dz3 dz3Var = new dz3((byte) 2, recyclerView.getContext(), this);
            dz3Var.a = i;
            v0(dz3Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
