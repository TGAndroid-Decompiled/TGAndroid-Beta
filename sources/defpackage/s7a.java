package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class s7a extends gb5 {
    public final byte Q;
    public final e9a R;

    public s7a(e9a e9aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = e9aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    my3 my3Var = new my3((byte) 3, recyclerView.getContext(), this);
                    my3Var.a = i;
                    v0(my3Var);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                try {
                    my3 my3Var2 = new my3((byte) 5, recyclerView.getContext(), this);
                    my3Var2.a = i;
                    v0(my3Var2);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
