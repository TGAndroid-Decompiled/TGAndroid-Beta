package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tm8 extends da9 {
    public final byte a;
    public final an8 b;

    public tm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                an8Var.b.invalidate();
                an8Var.E0();
                return;
            default:
                an8Var.b.invalidate();
                an8Var.E0();
                return;
        }
    }
}
