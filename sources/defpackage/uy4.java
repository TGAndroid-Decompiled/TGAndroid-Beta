package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class uy4 extends sh9 {
    public final byte a;
    public final dz4 b;

    public uy4(dz4 dz4Var, byte b) {
        this.a = b;
        this.b = dz4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dz4 dz4Var = this.b;
        switch (b) {
            case 0:
                dz4Var.invalidate();
                return;
            default:
                r7 r7Var = dz4Var.K;
                if (dz4Var.n.M1 && r7Var != null && r7Var.getSearchField() != null) {
                    nm.x1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
