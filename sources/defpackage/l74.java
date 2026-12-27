package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class l74 extends rh5 {
    public final j94 Q;

    public l74(j94 j94Var) {
        super(8);
        this.Q = j94Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        try {
            a34 a34Var = new a34((byte) 2, recyclerView.getContext(), this);
            a34Var.a = i;
            v0(a34Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
