package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b14 extends u75 {
    public final a34 Q;

    public b14(a34 a34Var) {
        super(8);
        this.Q = a34Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        try {
            mw3 mw3Var = new mw3((byte) 2, recyclerView.getContext(), this);
            mw3Var.a = i;
            v0(mw3Var);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
