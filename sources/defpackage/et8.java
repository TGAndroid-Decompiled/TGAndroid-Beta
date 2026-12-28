package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class et8 extends ag9 {
    public final byte a;
    public final lt8 b;

    public et8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b.invalidate();
                lt8Var.z0();
                return;
            default:
                lt8Var.b.invalidate();
                lt8Var.z0();
                return;
        }
    }
}
