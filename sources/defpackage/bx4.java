package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class bx4 extends pf9 {
    public final byte a;
    public final kx4 b;

    public bx4(kx4 kx4Var, byte b) {
        this.a = b;
        this.b = kx4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                kx4Var.invalidate();
                return;
            default:
                t7 t7Var = kx4Var.H;
                if (kx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    am.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
