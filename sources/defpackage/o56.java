package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class o56 extends lp9 {
    public final di6 a;
    public final a66 b;

    public o56(a66 a66Var, di6 di6Var) {
        this.b = a66Var;
        this.a = di6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a66 a66Var = this.b;
        a66Var.E0();
        if (a66Var.K1 && !a66Var.J1) {
            if (a66Var.L1 - this.a.M0() < 10) {
                a66Var.A0();
            }
        }
    }
}
