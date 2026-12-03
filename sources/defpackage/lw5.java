package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lw5 extends fd9 {
    public final w86 a;
    public final yw5 b;

    public lw5(yw5 yw5Var, w86 w86Var) {
        this.b = yw5Var;
        this.a = w86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yw5 yw5Var = this.b;
        yw5Var.D0();
        if (yw5Var.H1 && !yw5Var.G1) {
            if (yw5Var.I1 - this.a.M0() < 10) {
                yw5Var.z0();
            }
        }
    }
}
