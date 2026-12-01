package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gp8 extends oc9 {
    public final byte a;
    public final np8 b;

    public gp8(np8 np8Var, byte b) {
        this.a = b;
        this.b = np8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        np8 np8Var = this.b;
        switch (b) {
            case 0:
                np8Var.b.invalidate();
                np8Var.y0();
                return;
            default:
                np8Var.b.invalidate();
                np8Var.y0();
                return;
        }
    }
}
