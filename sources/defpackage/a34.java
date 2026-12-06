package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class a34 extends v44 {
    public final w44 d;

    public a34(w44 w44Var) {
        super(w44Var, 1);
        this.d = w44Var;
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
        w44 w44Var = this.d;
        x24 x24Var = w44Var.R;
        w44Var.V(x24Var.H0());
        super.b(recyclerView, i, i2);
        w34 w34Var = w44Var.T;
        if (w34Var != null && w44Var.Q.getAdapter() == w34Var) {
            w34 w34Var2 = w34Var.y.a;
            if (!w34Var2.G.W.G && !w34Var2.F) {
                if (x24Var.M0() + 20 > w34Var.b()) {
                    v34 v34Var = w34Var.y;
                    Objects.requireNonNull(v34Var);
                    ul.e3(new dy3(v34Var, (byte) 7));
                }
            }
        }
    }
}
