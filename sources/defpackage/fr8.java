package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class fr8 extends ke9 {
    public final byte a;
    public final mr8 b;

    public fr8(mr8 mr8Var, byte b) {
        this.a = b;
        this.b = mr8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        mr8 mr8Var = this.b;
        switch (b) {
            case 0:
                mr8Var.b.invalidate();
                mr8Var.y0();
                return;
            default:
                mr8Var.b.invalidate();
                mr8Var.y0();
                return;
        }
    }
}
