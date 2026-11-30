package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class bo8 extends kb9 {
    public final byte a;
    public final io8 b;

    public bo8(io8 io8Var, byte b) {
        this.a = b;
        this.b = io8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        io8 io8Var = this.b;
        switch (b) {
            case 0:
                io8Var.b.invalidate();
                io8Var.E0();
                return;
            default:
                io8Var.b.invalidate();
                io8Var.E0();
                return;
        }
    }
}
