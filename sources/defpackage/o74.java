package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class o74 extends i94 {
    public final j94 d;

    public o74(j94 j94Var) {
        super(j94Var, 1);
        this.d = j94Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        j94 j94Var = this.d;
        l74 l74Var = j94Var.U;
        j94Var.U(l74Var.H0());
        super.b(recyclerView, i, i2);
        j84 j84Var = j94Var.W;
        if (j84Var != null && j94Var.T.getAdapter() == j84Var) {
            j84 j84Var2 = j84Var.y.a;
            if (!j84Var2.J.c0.J && !j84Var2.I) {
                if (l74Var.M0() + 20 > j84Var.b()) {
                    i84 i84Var = j84Var.y;
                    Objects.requireNonNull(i84Var);
                    an.h3(new g24(i84Var, (byte) 9));
                }
            }
        }
    }
}
