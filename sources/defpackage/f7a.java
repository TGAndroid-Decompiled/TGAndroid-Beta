package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f7a extends ba5 {
    public final byte Q;
    public final r8a R;

    public f7a(r8a r8aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = r8aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    ky3 ky3Var = new ky3((byte) 3, recyclerView.getContext(), this);
                    ky3Var.a = i;
                    v0(ky3Var);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                try {
                    ky3 ky3Var2 = new ky3((byte) 5, recyclerView.getContext(), this);
                    ky3Var2.a = i;
                    v0(ky3Var2);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
