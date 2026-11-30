package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ku4 extends da9 {
    public final byte a;
    public final tu4 b;

    public ku4(tu4 tu4Var, byte b) {
        this.a = b;
        this.b = tu4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tu4 tu4Var = this.b;
        switch (b) {
            case 0:
                tu4Var.invalidate();
                return;
            default:
                r7 r7Var = tu4Var.H;
                if (tu4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
