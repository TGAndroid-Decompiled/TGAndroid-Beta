package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class a89 extends pc9 {
    public final a86 a;
    public final g89 b;

    public a89(g89 g89Var, a86 a86Var) {
        this.b = g89Var;
        this.a = a86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        g89 g89Var = this.b;
        if (g89Var.x && g89Var.y && !g89Var.w) {
            int M0 = this.a.M0();
            loadCount = g89Var.getLoadCount();
            if (M0 >= (g89Var.f.b() - 1) - loadCount) {
                g89Var.c();
            }
        }
    }
}
