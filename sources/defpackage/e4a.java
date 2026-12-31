package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class e4a extends va5 {
    public final byte Q;
    public final q5a R;

    public e4a(q5a q5aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = q5aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    iy3 iy3Var = new iy3((byte) 3, recyclerView.getContext(), this);
                    iy3Var.a = i;
                    v0(iy3Var);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    iy3 iy3Var2 = new iy3((byte) 5, recyclerView.getContext(), this);
                    iy3Var2.a = i;
                    v0(iy3Var2);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
