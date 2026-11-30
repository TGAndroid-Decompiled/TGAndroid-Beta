package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tu4 extends kb9 {
    public final byte a;
    public final cv4 b;

    public tu4(cv4 cv4Var, byte b) {
        this.a = b;
        this.b = cv4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cv4 cv4Var = this.b;
        switch (b) {
            case 0:
                cv4Var.invalidate();
                return;
            default:
                r7 r7Var = cv4Var.H;
                if (cv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    hl.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
