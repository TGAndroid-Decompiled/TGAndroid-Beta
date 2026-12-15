package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nc9 extends xg9 {
    public final qb6 a;
    public final tc9 b;

    public nc9(tc9 tc9Var, qb6 qb6Var) {
        this.b = tc9Var;
        this.a = qb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        tc9 tc9Var = this.b;
        if (tc9Var.x && tc9Var.y && !tc9Var.w) {
            int M0 = this.a.M0();
            loadCount = tc9Var.getLoadCount();
            if (M0 >= (tc9Var.f.b() - 1) - loadCount) {
                tc9Var.c();
            }
        }
    }
}
