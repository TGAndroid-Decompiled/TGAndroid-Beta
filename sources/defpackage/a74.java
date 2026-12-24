package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class a74 extends ai5 {
    public final p94 Q;

    public a74(p94 p94Var) {
        super(5);
        this.Q = p94Var;
    }

    @Override
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        int n0 = super.n0(i, em2Var, sp9Var);
        p94 p94Var = this.Q;
        if (n0 != 0 && p94Var.H0.getScrollState() == 1) {
            p94Var.b2 = false;
            p94Var.Y();
        }
        if (p94Var.X0 == null) {
            j74 j74Var = new j74(p94Var, p94Var.g1, p94Var.x1.a(), p94Var.x1.f(), (byte) 0);
            p94Var.X0 = j74Var;
            j74Var.a();
        }
        p94Var.X0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        try {
            fi6 fi6Var = new fi6(recyclerView.getContext(), 2);
            fi6Var.a = i;
            v0(fi6Var);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
