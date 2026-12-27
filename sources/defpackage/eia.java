package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class eia extends rh5 {
    public final byte Q;
    public final pja R;

    public eia(pja pjaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = pjaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    a34 a34Var = new a34((byte) 3, recyclerView.getContext(), this);
                    a34Var.a = i;
                    v0(a34Var);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                try {
                    a34 a34Var2 = new a34((byte) 5, recyclerView.getContext(), this);
                    a34Var2.a = i;
                    v0(a34Var2);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
