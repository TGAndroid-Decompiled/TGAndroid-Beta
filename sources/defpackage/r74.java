package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class r74 extends ai5 {
    public final p94 Q;

    public r74(p94 p94Var) {
        super(8);
        this.Q = p94Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        try {
            f34 f34Var = new f34((byte) 2, recyclerView.getContext(), this);
            f34Var.a = i;
            v0(f34Var);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
