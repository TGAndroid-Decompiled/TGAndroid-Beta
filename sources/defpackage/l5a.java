package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class l5a extends l95 {
    public final byte Q;
    public final x6a R;

    public l5a(x6a x6aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = x6aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    ey3 ey3Var = new ey3((byte) 3, recyclerView.getContext(), this);
                    ey3Var.a = i;
                    v0(ey3Var);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                try {
                    ey3 ey3Var2 = new ey3((byte) 5, recyclerView.getContext(), this);
                    ey3Var2.a = i;
                    v0(ey3Var2);
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
