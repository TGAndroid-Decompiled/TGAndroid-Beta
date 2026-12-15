package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class n34 extends yb5 {
    public final m54 Q;

    public n34(m54 m54Var) {
        super(8);
        this.Q = m54Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        try {
            az3 az3Var = new az3((byte) 2, recyclerView.getContext(), this);
            az3Var.a = i;
            v0(az3Var);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
