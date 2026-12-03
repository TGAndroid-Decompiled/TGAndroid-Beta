package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kw4 extends fd9 {
    public final byte a;
    public final tw4 b;

    public kw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                tw4Var.invalidate();
                return;
            default:
                r7 r7Var = tw4Var.H;
                if (tw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    pl.v1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
