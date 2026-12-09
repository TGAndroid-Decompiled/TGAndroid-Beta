package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b34 extends gb5 {
    public final a54 Q;

    public b34(a54 a54Var) {
        super(8);
        this.Q = a54Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        try {
            oy3 oy3Var = new oy3((byte) 2, recyclerView.getContext(), this);
            oy3Var.a = i;
            v0(oy3Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
