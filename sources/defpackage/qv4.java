package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qv4 extends oc9 {
    public final byte a;
    public final zv4 b;

    public qv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                zv4Var.invalidate();
                return;
            default:
                r7 r7Var = zv4Var.H;
                if (zv4Var.n.J1 && r7Var != null && r7Var.getSearchField() != null) {
                    gl.u1(r7Var.getSearchContainer());
                    return;
                }
                return;
        }
    }
}
