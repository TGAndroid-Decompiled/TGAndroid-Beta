package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class k8a extends nd5 {
    public final byte Q;
    public final v9a R;

    public k8a(v9a v9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = v9aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    yz3 yz3Var = new yz3((byte) 3, recyclerView.getContext(), this);
                    yz3Var.a = i;
                    v0(yz3Var);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                try {
                    yz3 yz3Var2 = new yz3((byte) 5, recyclerView.getContext(), this);
                    yz3Var2.a = i;
                    v0(yz3Var2);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
