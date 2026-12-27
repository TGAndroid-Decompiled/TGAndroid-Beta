package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class u64 extends rh5 {
    public final j94 Q;

    public u64(j94 j94Var) {
        super(5);
        this.Q = j94Var;
    }

    @Override
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int n0 = super.n0(i, vl2Var, mp9Var);
        j94 j94Var = this.Q;
        if (n0 != 0 && j94Var.H0.getScrollState() == 1) {
            j94Var.b2 = false;
            j94Var.Y();
        }
        if (j94Var.X0 == null) {
            d74 d74Var = new d74(j94Var, j94Var.g1, j94Var.x1.a(), j94Var.x1.f(), (byte) 0);
            j94Var.X0 = d74Var;
            d74Var.a();
        }
        j94Var.X0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        try {
            zh6 zh6Var = new zh6(recyclerView.getContext(), 2);
            zh6Var.a = i;
            v0(zh6Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
