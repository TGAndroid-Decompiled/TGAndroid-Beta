package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class mr8 extends ue9 {
    public final byte a;
    public final tr8 b;

    public mr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.b.invalidate();
                tr8Var.y0();
                return;
            default:
                tr8Var.b.invalidate();
                tr8Var.y0();
                return;
        }
    }
}
