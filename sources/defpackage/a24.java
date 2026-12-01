package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class a24 extends v34 {
    public final w34 d;

    public a24(w34 w34Var) {
        super(w34Var, 1);
        this.d = w34Var;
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
        w34 w34Var = this.d;
        x14 x14Var = w34Var.R;
        w34Var.V(x14Var.H0());
        super.b(recyclerView, i, i2);
        w24 w24Var = w34Var.T;
        if (w24Var != null && w34Var.Q.getAdapter() == w24Var) {
            w24 w24Var2 = w24Var.y.a;
            if (!w24Var2.G.W.G && !w24Var2.F) {
                if (x14Var.M0() + 20 > w24Var.b()) {
                    v24 v24Var = w24Var.y;
                    Objects.requireNonNull(v24Var);
                    gl.d3(new zw3(v24Var, (byte) 8));
                }
            }
        }
    }
}
