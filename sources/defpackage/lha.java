package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lha extends wh5 {
    public final byte Q;
    public final xia R;

    public lha(xia xiaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = xiaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    d34 d34Var = new d34((byte) 3, recyclerView.getContext(), this);
                    d34Var.a = i;
                    v0(d34Var);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                try {
                    d34 d34Var2 = new d34((byte) 5, recyclerView.getContext(), this);
                    d34Var2.a = i;
                    v0(d34Var2);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
