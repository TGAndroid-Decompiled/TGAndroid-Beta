package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class aa9 extends ke9 {
    public final g96 a;
    public final ga9 b;

    public aa9(ga9 ga9Var, g96 g96Var) {
        this.b = ga9Var;
        this.a = g96Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        ga9 ga9Var = this.b;
        if (ga9Var.x && ga9Var.y && !ga9Var.w) {
            int M0 = this.a.M0();
            loadCount = ga9Var.getLoadCount();
            if (M0 >= (ga9Var.f.b() - 1) - loadCount) {
                ga9Var.c();
            }
        }
    }
}
