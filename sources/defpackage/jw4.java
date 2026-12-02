package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class jw4 extends fd9 {
    public final byte a;
    public final sw4 b;

    public jw4(sw4 sw4Var, byte b) {
        this.a = b;
        this.b = sw4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        sw4 sw4Var = this.b;
        switch (b) {
            case 0:
                sw4Var.invalidate();
                return;
            default:
                r7 r7Var = sw4Var.H;
                if (sw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    ol.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
