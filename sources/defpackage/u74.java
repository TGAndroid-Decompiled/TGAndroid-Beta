package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class u74 extends o94 {
    public final p94 d;

    public u74(p94 p94Var) {
        super(p94Var, 1);
        this.d = p94Var;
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
        p94 p94Var = this.d;
        r74 r74Var = p94Var.U;
        p94Var.U(r74Var.H0());
        super.b(recyclerView, i, i2);
        p84 p84Var = p94Var.W;
        if (p84Var != null && p94Var.T.getAdapter() == p84Var) {
            p84 p84Var2 = p84Var.y.a;
            if (!p84Var2.J.c0.J && !p84Var2.I) {
                if (r74Var.M0() + 20 > p84Var.b()) {
                    o84 o84Var = p84Var.y;
                    Objects.requireNonNull(o84Var);
                    cn.g3(new j24(o84Var, (byte) 10));
                }
            }
        }
    }
}
