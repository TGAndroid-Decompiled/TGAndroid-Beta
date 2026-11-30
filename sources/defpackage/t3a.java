package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t3a extends u75 {
    public final byte Q;
    public final f5a R;

    public t3a(f5a f5aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = f5aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    mw3 mw3Var = new mw3((byte) 3, recyclerView.getContext(), this);
                    mw3Var.a = i;
                    v0(mw3Var);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                try {
                    mw3 mw3Var2 = new mw3((byte) 5, recyclerView.getContext(), this);
                    mw3Var2.a = i;
                    v0(mw3Var2);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
        }
    }
}
