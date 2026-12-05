package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t24 extends v95 {
    public final s44 Q;

    public t24(s44 s44Var) {
        super(8);
        this.Q = s44Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        try {
            gy3 gy3Var = new gy3((byte) 2, recyclerView.getContext(), this);
            gy3Var.a = i;
            v0(gy3Var);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
