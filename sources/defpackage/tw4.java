package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tw4 extends ke9 {
    public final byte a;
    public final cx4 b;

    public tw4(cx4 cx4Var, byte b) {
        this.a = b;
        this.b = cx4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cx4 cx4Var = this.b;
        switch (b) {
            case 0:
                cx4Var.invalidate();
                return;
            default:
                s7 s7Var = cx4Var.H;
                if (cx4Var.n.J1 && s7Var != null && s7Var.getSearchField() != null) {
                    pl.v1(s7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
