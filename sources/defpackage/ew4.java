package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ew4 extends hc9 {
    public final byte a;
    public final nw4 b;

    public ew4(nw4 nw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                nw4Var.invalidate();
                return;
            default:
                t7 t7Var = nw4Var.K;
                if (nw4Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    pm.x1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
