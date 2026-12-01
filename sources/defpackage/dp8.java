package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dp8 extends lc9 {
    public final byte a;
    public final kp8 b;

    public dp8(kp8 kp8Var, byte b) {
        this.a = b;
        this.b = kp8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        kp8 kp8Var = this.b;
        switch (b) {
            case 0:
                kp8Var.b.invalidate();
                kp8Var.y0();
                return;
            default:
                kp8Var.b.invalidate();
                kp8Var.y0();
                return;
        }
    }
}
