package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class hp8 extends pc9 {
    public final byte a;
    public final op8 b;

    public hp8(op8 op8Var, byte b) {
        this.a = b;
        this.b = op8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        op8 op8Var = this.b;
        switch (b) {
            case 0:
                op8Var.b.invalidate();
                op8Var.y0();
                return;
            default:
                op8Var.b.invalidate();
                op8Var.y0();
                return;
        }
    }
}
