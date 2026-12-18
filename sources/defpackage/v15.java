package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class v15 extends sn9 {
    public final byte a;
    public final e25 b;

    public v15(e25 e25Var, byte b) {
        this.a = b;
        this.b = e25Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        e25 e25Var = this.b;
        switch (b) {
            case 0:
                e25Var.invalidate();
                return;
            default:
                t7 t7Var = e25Var.K;
                if (e25Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    cm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
