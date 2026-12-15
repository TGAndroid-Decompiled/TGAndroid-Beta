package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class hc9 extends rg9 {
    public final lb6 a;
    public final nc9 b;

    public hc9(nc9 nc9Var, lb6 lb6Var) {
        this.b = nc9Var;
        this.a = lb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        nc9 nc9Var = this.b;
        if (nc9Var.x && nc9Var.y && !nc9Var.w) {
            int M0 = this.a.M0();
            loadCount = nc9Var.getLoadCount();
            if (M0 >= (nc9Var.f.b() - 1) - loadCount) {
                nc9Var.c();
            }
        }
    }
}
