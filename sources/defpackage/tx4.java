package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tx4 extends xg9 {
    public final byte a;
    public final dy4 b;

    public tx4(dy4 dy4Var, byte b) {
        this.a = b;
        this.b = dy4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dy4 dy4Var = this.b;
        switch (b) {
            case 0:
                dy4Var.invalidate();
                return;
            default:
                t7 t7Var = dy4Var.H;
                if (dy4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
