package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vp8 extends ed9 {
    public final byte a;
    public final cq8 b;

    public vp8(cq8 cq8Var, byte b) {
        this.a = b;
        this.b = cq8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        cq8 cq8Var = this.b;
        switch (b) {
            case 0:
                cq8Var.b.invalidate();
                cq8Var.y0();
                return;
            default:
                cq8Var.b.invalidate();
                cq8Var.y0();
                return;
        }
    }
}
