package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class s24 extends l95 {
    public final r44 Q;

    public s24(r44 r44Var) {
        super(8);
        this.Q = r44Var;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        try {
            ey3 ey3Var = new ey3((byte) 2, recyclerView.getContext(), this);
            ey3Var.a = i;
            v0(ey3Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
