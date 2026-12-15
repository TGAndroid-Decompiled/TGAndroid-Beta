package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ht8 extends rg9 {
    public final byte a;
    public final ot8 b;

    public ht8(ot8 ot8Var, byte b) {
        this.a = b;
        this.b = ot8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ot8 ot8Var = this.b;
        switch (b) {
            case 0:
                ot8Var.b.invalidate();
                ot8Var.y0();
                return;
            default:
                ot8Var.b.invalidate();
                ot8Var.y0();
                return;
        }
    }
}
