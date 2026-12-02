package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kw5 extends fd9 {
    public final v86 a;
    public final xw5 b;

    public kw5(xw5 xw5Var, v86 v86Var) {
        this.b = xw5Var;
        this.a = v86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xw5 xw5Var = this.b;
        xw5Var.D0();
        if (xw5Var.H1 && !xw5Var.G1) {
            if (xw5Var.I1 - this.a.M0() < 10) {
                xw5Var.z0();
            }
        }
    }
}
