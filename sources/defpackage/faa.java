package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class faa extends pd5 {
    public final byte Q;
    public final qba R;

    public faa(qba qbaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = qbaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    zz3 zz3Var = new zz3((byte) 3, recyclerView.getContext(), this);
                    zz3Var.a = i;
                    v0(zz3Var);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                try {
                    zz3 zz3Var2 = new zz3((byte) 5, recyclerView.getContext(), this);
                    zz3Var2.a = i;
                    v0(zz3Var2);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
