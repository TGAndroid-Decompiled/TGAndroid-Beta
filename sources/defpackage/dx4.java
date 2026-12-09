package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dx4 extends yf9 {
    public final byte a;
    public final mx4 b;

    public dx4(mx4 mx4Var, byte b) {
        this.a = b;
        this.b = mx4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        mx4 mx4Var = this.b;
        switch (b) {
            case 0:
                mx4Var.invalidate();
                return;
            default:
                t7 t7Var = mx4Var.H;
                if (mx4Var.n.J1 && t7Var != null && t7Var.getSearchField() != null) {
                    bm.w1(t7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
