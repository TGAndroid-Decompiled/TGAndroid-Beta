package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class t25 extends fp9 {
    public final byte a;
    public final c35 b;

    public t25(c35 c35Var, byte b) {
        this.a = b;
        this.b = c35Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        c35 c35Var = this.b;
        switch (b) {
            case 0:
                c35Var.invalidate();
                return;
            default:
                t7 t7Var = c35Var.K;
                if (c35Var.n.M1 && t7Var != null && t7Var.getSearchField() != null) {
                    an.x1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
