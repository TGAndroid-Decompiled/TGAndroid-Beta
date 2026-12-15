package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rd5 extends xg9 {
    public final xf5 a;

    public rd5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xf5 xf5Var = this.a;
        xf5Var.b.invalidate();
        xf5Var.P3.invalidate();
    }
}
