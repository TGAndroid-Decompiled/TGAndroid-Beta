package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class k64 extends tg5 {
    public final i84 Q;

    public k64(i84 i84Var) {
        super(8);
        this.Q = i84Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        try {
            x14 x14Var = new x14((byte) 2, recyclerView.getContext(), this);
            x14Var.a = i;
            v0(x14Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
