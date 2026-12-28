package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ty4 extends ag9 {
    public final byte a;
    public final cz4 b;

    public ty4(cz4 cz4Var, byte b) {
        this.a = b;
        this.b = cz4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cz4 cz4Var = this.b;
        switch (b) {
            case 0:
                cz4Var.invalidate();
                return;
            default:
                r7 r7Var = cz4Var.K;
                if (cz4Var.n.M1 && r7Var != null && r7Var.getSearchField() != null) {
                    nm.x1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
