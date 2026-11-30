package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class q59 extends da9 {
    public final a66 a;
    public final w59 b;

    public q59(w59 w59Var, a66 a66Var) {
        this.b = w59Var;
        this.a = a66Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        w59 w59Var = this.b;
        if (w59Var.x && w59Var.y && !w59Var.w) {
            int M0 = this.a.M0();
            loadCount = w59Var.getLoadCount();
            if (M0 >= (w59Var.f.b() - 1) - loadCount) {
                w59Var.c();
            }
        }
    }
}
