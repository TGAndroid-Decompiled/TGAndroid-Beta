package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pv5 extends lc9 {
    public final a86 a;
    public final cw5 b;

    public pv5(cw5 cw5Var, a86 a86Var) {
        this.b = cw5Var;
        this.a = a86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cw5 cw5Var = this.b;
        cw5Var.D0();
        if (cw5Var.H1 && !cw5Var.G1) {
            if (cw5Var.I1 - this.a.M0() < 10) {
                cw5Var.z0();
            }
        }
    }
}
