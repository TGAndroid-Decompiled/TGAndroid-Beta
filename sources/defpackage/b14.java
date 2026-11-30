package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class b14 extends w24 {
    public final x24 d;

    public b14(x24 x24Var) {
        super(x24Var, 1);
        this.d = x24Var;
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
        x24 x24Var = this.d;
        y04 y04Var = x24Var.R;
        x24Var.U(y04Var.H0());
        super.b(recyclerView, i, i2);
        x14 x14Var = x24Var.T;
        if (x14Var != null && x24Var.Q.getAdapter() == x14Var) {
            x14 x14Var2 = x14Var.y.a;
            if (!x14Var2.G.W.G && !x14Var2.F) {
                if (y04Var.M0() + 20 > x14Var.b()) {
                    w14 w14Var = x14Var.y;
                    Objects.requireNonNull(w14Var);
                    gl.d3(new uw3(w14Var, (byte) 5));
                }
            }
        }
    }
}
