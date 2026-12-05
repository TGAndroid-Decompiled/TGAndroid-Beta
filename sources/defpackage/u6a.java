package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class u6a extends v95 {
    public final byte Q;
    public final g8a R;

    public u6a(g8a g8aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = g8aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    gy3 gy3Var = new gy3((byte) 3, recyclerView.getContext(), this);
                    gy3Var.a = i;
                    v0(gy3Var);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                try {
                    gy3 gy3Var2 = new gy3((byte) 5, recyclerView.getContext(), this);
                    gy3Var2.a = i;
                    v0(gy3Var2);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
