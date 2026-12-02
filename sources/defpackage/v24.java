package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class v24 extends q44 {
    public final r44 d;

    public v24(r44 r44Var) {
        super(r44Var, 1);
        this.d = r44Var;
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
        r44 r44Var = this.d;
        s24 s24Var = r44Var.R;
        r44Var.V(s24Var.H0());
        super.b(recyclerView, i, i2);
        r34 r34Var = r44Var.T;
        if (r34Var != null && r44Var.Q.getAdapter() == r34Var) {
            r34 r34Var2 = r34Var.y.a;
            if (!r34Var2.G.W.G && !r34Var2.F) {
                if (s24Var.M0() + 20 > r34Var.b()) {
                    q34 q34Var = r34Var.y;
                    Objects.requireNonNull(q34Var);
                    ol.d3(new xx3(q34Var, (byte) 7));
                }
            }
        }
    }
}
