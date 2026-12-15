package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kt8 extends ug9 {
    public final byte a;
    public final rt8 b;

    public kt8(rt8 rt8Var, byte b) {
        this.a = b;
        this.b = rt8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        rt8 rt8Var = this.b;
        switch (b) {
            case 0:
                rt8Var.b.invalidate();
                rt8Var.y0();
                return;
            default:
                rt8Var.b.invalidate();
                rt8Var.y0();
                return;
        }
    }
}
