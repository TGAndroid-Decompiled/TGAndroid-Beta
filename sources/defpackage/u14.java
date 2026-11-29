package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class u14 extends m75 {
    public final t34 Q;

    public u14(t34 t34Var) {
        super(8);
        this.Q = t34Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        try {
            gx3 gx3Var = new gx3((byte) 2, recyclerView.getContext(), this);
            gx3Var.a = i;
            v0(gx3Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
