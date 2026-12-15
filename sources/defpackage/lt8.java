package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lt8 extends vg9 {
    public final byte a;
    public final st8 b;

    public lt8(st8 st8Var, byte b) {
        this.a = b;
        this.b = st8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        st8 st8Var = this.b;
        switch (b) {
            case 0:
                st8Var.b.invalidate();
                st8Var.y0();
                return;
            default:
                st8Var.b.invalidate();
                st8Var.y0();
                return;
        }
    }
}
