package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class e34 extends z44 {
    public final a54 d;

    public e34(a54 a54Var) {
        super(a54Var, 1);
        this.d = a54Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.g0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a54 a54Var = this.d;
        b34 b34Var = a54Var.R;
        a54Var.V(b34Var.H0());
        super.b(recyclerView, i, i2);
        a44 a44Var = a54Var.T;
        if (a44Var != null && a54Var.Q.getAdapter() == a44Var) {
            a44 a44Var2 = a44Var.y.a;
            if (!a44Var2.G.W.G && !a44Var2.F) {
                if (b34Var.M0() + 20 > a44Var.b()) {
                    z34 z34Var = a44Var.y;
                    Objects.requireNonNull(z34Var);
                    bm.f3(new ux3(z34Var, (byte) 9));
                }
            }
        }
    }
}
