package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class v4a extends s85 {
    public final byte Q;
    public final h6a R;

    public v4a(h6a h6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = h6aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    kx3 kx3Var = new kx3((byte) 3, recyclerView.getContext(), this);
                    kx3Var.a = i;
                    v0(kx3Var);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                try {
                    kx3 kx3Var2 = new kx3((byte) 5, recyclerView.getContext(), this);
                    kx3Var2.a = i;
                    v0(kx3Var2);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
