package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ev8 extends si9 {
    public final byte a;
    public final lv8 b;

    public ev8(lv8 lv8Var, byte b) {
        this.a = b;
        this.b = lv8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        lv8 lv8Var = this.b;
        switch (b) {
            case 0:
                lv8Var.b.invalidate();
                lv8Var.z0();
                return;
            default:
                lv8Var.b.invalidate();
                lv8Var.z0();
                return;
        }
    }
}
