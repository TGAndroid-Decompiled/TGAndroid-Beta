package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pv4 extends pc9 {
    public final byte a;
    public final yv4 b;

    public pv4(yv4 yv4Var, byte b) {
        this.a = b;
        this.b = yv4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        yv4 yv4Var = this.b;
        switch (b) {
            case 0:
                yv4Var.invalidate();
                return;
            default:
                r7 r7Var = yv4Var.H;
                if (yv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
