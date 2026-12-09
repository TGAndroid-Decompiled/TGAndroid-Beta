package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rs8 extends yf9 {
    public final byte a;
    public final ys8 b;

    public rs8(ys8 ys8Var, byte b) {
        this.a = b;
        this.b = ys8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        ys8 ys8Var = this.b;
        switch (b) {
            case 0:
                ys8Var.b.invalidate();
                ys8Var.y0();
                return;
            default:
                ys8Var.b.invalidate();
                ys8Var.y0();
                return;
        }
    }
}
