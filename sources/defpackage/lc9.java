package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lc9 extends vg9 {
    public final ob6 a;
    public final rc9 b;

    public lc9(rc9 rc9Var, ob6 ob6Var) {
        this.b = rc9Var;
        this.a = ob6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        rc9 rc9Var = this.b;
        if (rc9Var.x && rc9Var.y && !rc9Var.w) {
            int M0 = this.a.M0();
            loadCount = rc9Var.getLoadCount();
            if (M0 >= (rc9Var.f.b() - 1) - loadCount) {
                rc9Var.c();
            }
        }
    }
}
