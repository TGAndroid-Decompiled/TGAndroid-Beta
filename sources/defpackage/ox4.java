package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ox4 extends rg9 {
    public final byte a;
    public final yx4 b;

    public ox4(yx4 yx4Var, byte b) {
        this.a = b;
        this.b = yx4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                yx4Var.invalidate();
                return;
            default:
                t7 t7Var = yx4Var.H;
                if (yx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
