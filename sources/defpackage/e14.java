package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
public final class e14 extends z24 {
    public final a34 d;

    public e14(a34 a34Var) {
        super(a34Var, 1);
        this.d = a34Var;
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
        a34 a34Var = this.d;
        b14 b14Var = a34Var.R;
        a34Var.U(b14Var.H0());
        super.b(recyclerView, i, i2);
        a24 a24Var = a34Var.T;
        if (a24Var != null && a34Var.Q.getAdapter() == a24Var) {
            a24 a24Var2 = a24Var.y.a;
            if (!a24Var2.G.W.G && !a24Var2.F) {
                if (b14Var.M0() + 20 > a24Var.b()) {
                    z14 z14Var = a24Var.y;
                    Objects.requireNonNull(z14Var);
                    hl.d3(new xw3(z14Var, (byte) 5));
                }
            }
        }
    }
}
