package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class b24 extends w34 {
    public final x34 d;

    public b24(x34 x34Var) {
        super(x34Var, 1);
        this.d = x34Var;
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
        x34 x34Var = this.d;
        y14 y14Var = x34Var.R;
        x34Var.V(y14Var.H0());
        super.b(recyclerView, i, i2);
        x24 x24Var = x34Var.T;
        if (x24Var != null && x34Var.Q.getAdapter() == x24Var) {
            x24 x24Var2 = x24Var.y.a;
            if (!x24Var2.G.W.G && !x24Var2.F) {
                if (y14Var.M0() + 20 > x24Var.b()) {
                    w24 w24Var = x24Var.y;
                    Objects.requireNonNull(w24Var);
                    gl.d3(new px3(w24Var, (byte) 6));
                }
            }
        }
    }
}
