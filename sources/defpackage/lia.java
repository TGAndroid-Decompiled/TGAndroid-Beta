package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lia extends ai5 {
    public final byte Q;
    public final xja R;

    public lia(xja xjaVar, byte b) {
        super(40);
        this.Q = b;
        this.R = xjaVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    f34 f34Var = new f34((byte) 3, recyclerView.getContext(), this);
                    f34Var.a = i;
                    v0(f34Var);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                try {
                    f34 f34Var2 = new f34((byte) 5, recyclerView.getContext(), this);
                    f34Var2.a = i;
                    v0(f34Var2);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
