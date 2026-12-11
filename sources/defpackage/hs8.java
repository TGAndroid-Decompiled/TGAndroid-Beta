package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class hs8 extends pf9 {
    public final byte a;
    public final os8 b;

    public hs8(os8 os8Var, byte b) {
        this.a = b;
        this.b = os8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        os8 os8Var = this.b;
        switch (b) {
            case 0:
                os8Var.b.invalidate();
                os8Var.y0();
                return;
            default:
                os8Var.b.invalidate();
                os8Var.y0();
                return;
        }
    }
}
