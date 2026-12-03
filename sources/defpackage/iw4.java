package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class iw4 extends ed9 {
    public final byte a;
    public final rw4 b;

    public iw4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                rw4Var.invalidate();
                return;
            default:
                r7 r7Var = rw4Var.H;
                if (rw4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    ol.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
