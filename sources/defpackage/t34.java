package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class t34 extends o54 {
    public final p54 d;

    public t34(p54 p54Var) {
        super(p54Var, 1);
        this.d = p54Var;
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
        p54 p54Var = this.d;
        q34 q34Var = p54Var.R;
        p54Var.V(q34Var.H0());
        super.b(recyclerView, i, i2);
        p44 p44Var = p54Var.T;
        if (p44Var != null && p54Var.Q.getAdapter() == p44Var) {
            p44 p44Var2 = p44Var.y.a;
            if (!p44Var2.G.W.G && !p44Var2.F) {
                if (q34Var.M0() + 20 > p44Var.b()) {
                    o44 o44Var = p44Var.y;
                    Objects.requireNonNull(o44Var);
                    bm.f3(new wy3(o44Var, (byte) 7));
                }
            }
        }
    }
}
