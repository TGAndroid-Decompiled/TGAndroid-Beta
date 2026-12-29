package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class a44 extends t54 {
    public final u54 d;

    public a44(u54 u54Var) {
        super(u54Var, 1);
        this.d = u54Var;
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
        u54 u54Var = this.d;
        n34 n34Var = u54Var.U;
        u54Var.U(n34Var.H0());
        super.b(recyclerView, i, i2);
        v44 v44Var = u54Var.W;
        if (v44Var != null && u54Var.T.getAdapter() == v44Var) {
            v44 v44Var2 = v44Var.y.a;
            if (!v44Var2.J.c0.J && !v44Var2.I) {
                if (n34Var.M0() + 20 > v44Var.b()) {
                    u44 u44Var = v44Var.y;
                    Objects.requireNonNull(u44Var);
                    nm.h3(new xy3(u44Var, (byte) 11));
                }
            }
        }
    }
}
