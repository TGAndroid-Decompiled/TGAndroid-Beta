package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f46 extends sn9 {
    public final ug6 a;
    public final r46 b;

    public f46(r46 r46Var, ug6 ug6Var) {
        this.b = r46Var;
        this.a = ug6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        r46 r46Var = this.b;
        r46Var.D0();
        if (r46Var.K1 && !r46Var.J1) {
            if (r46Var.L1 - this.a.M0() < 10) {
                r46Var.y0();
            }
        }
    }
}
