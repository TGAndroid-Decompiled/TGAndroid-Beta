package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nt8 extends xg9 {
    public final byte a;
    public final ut8 b;

    public nt8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.b.invalidate();
                ut8Var.y0();
                return;
            default:
                ut8Var.b.invalidate();
                ut8Var.y0();
                return;
        }
    }
}
