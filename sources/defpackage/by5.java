package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class by5 extends pf9 {
    public final pa6 a;
    public final ny5 b;

    public by5(ny5 ny5Var, pa6 pa6Var) {
        this.b = ny5Var;
        this.a = pa6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ny5 ny5Var = this.b;
        ny5Var.D0();
        if (ny5Var.H1 && !ny5Var.G1) {
            if (ny5Var.I1 - this.a.M0() < 10) {
                ny5Var.z0();
            }
        }
    }
}
