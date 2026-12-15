package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qx4 extends ug9 {
    public final byte a;
    public final ay4 b;

    public qx4(ay4 ay4Var, byte b) {
        this.a = b;
        this.b = ay4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                ay4Var.invalidate();
                return;
            default:
                t7 t7Var = ay4Var.H;
                if (ay4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
