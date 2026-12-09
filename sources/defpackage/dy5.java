package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dy5 extends yf9 {
    public final ra6 a;
    public final py5 b;

    public dy5(py5 py5Var, ra6 ra6Var) {
        this.b = py5Var;
        this.a = ra6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        py5 py5Var = this.b;
        py5Var.D0();
        if (py5Var.H1 && !py5Var.G1) {
            if (py5Var.I1 - this.a.M0() < 10) {
                py5Var.z0();
            }
        }
    }
}
