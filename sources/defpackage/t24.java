package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t24 extends n95 {
    public final s44 Q;

    public t24(s44 s44Var) {
        super(8);
        this.Q = s44Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        try {
            fy3 fy3Var = new fy3((byte) 2, recyclerView.getContext(), this);
            fy3Var.a = i;
            v0(fy3Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
