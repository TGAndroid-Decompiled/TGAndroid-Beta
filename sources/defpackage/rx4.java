package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rx4 extends vg9 {
    public final byte a;
    public final by4 b;

    public rx4(by4 by4Var, byte b) {
        this.a = b;
        this.b = by4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        by4 by4Var = this.b;
        switch (b) {
            case 0:
                by4Var.invalidate();
                return;
            default:
                t7 t7Var = by4Var.H;
                if (by4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
