package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class su5 extends kb9 {
    public final e76 a;
    public final ev5 b;

    public su5(ev5 ev5Var, e76 e76Var) {
        this.b = ev5Var;
        this.a = e76Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ev5 ev5Var = this.b;
        ev5Var.J0();
        if (ev5Var.L1 && !ev5Var.K1) {
            if (ev5Var.M1 - this.a.M0() < 10) {
                ev5Var.F0();
            }
        }
    }
}
