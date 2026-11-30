package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class m2a extends r65 {
    public final byte Q;
    public final y3a R;

    public m2a(y3a y3aVar, byte b) {
        super(40);
        this.Q = b;
        this.R = y3aVar;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.Q) {
            case 0:
                try {
                    jw3 jw3Var = new jw3((byte) 3, recyclerView.getContext(), this);
                    jw3Var.a = i;
                    v0(jw3Var);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                try {
                    jw3 jw3Var2 = new jw3((byte) 5, recyclerView.getContext(), this);
                    jw3Var2.a = i;
                    v0(jw3Var2);
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
        }
    }
}
