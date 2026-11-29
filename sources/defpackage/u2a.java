package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class u2a extends m75 {
    public final byte Q;
    public final g4a R;

    public u2a(g4a g4aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = g4aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    gx3 gx3Var = new gx3((byte) 3, recyclerView.getContext(), this);
                    gx3Var.a = i;
                    v0(gx3Var);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                try {
                    gx3 gx3Var2 = new gx3((byte) 5, recyclerView.getContext(), this);
                    gx3Var2.a = i;
                    v0(gx3Var2);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
