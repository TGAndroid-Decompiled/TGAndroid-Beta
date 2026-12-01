package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qv5 extends oc9 {
    public final b86 a;
    public final dw5 b;

    public qv5(dw5 dw5Var, b86 b86Var) {
        this.b = dw5Var;
        this.a = b86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dw5 dw5Var = this.b;
        dw5Var.D0();
        if (dw5Var.H1 && !dw5Var.G1) {
            if (dw5Var.I1 - this.a.M0() < 10) {
                dw5Var.z0();
            }
        }
    }
}
