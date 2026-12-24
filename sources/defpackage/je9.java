package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class je9 extends si9 {
    public final cc6 a;
    public final pe9 b;

    public je9(pe9 pe9Var, cc6 cc6Var) {
        this.b = pe9Var;
        this.a = cc6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pe9 pe9Var = this.b;
        if (pe9Var.x && pe9Var.y && !pe9Var.w) {
            int M0 = this.a.M0();
            loadCount = pe9Var.getLoadCount();
            if (M0 >= (pe9Var.f.b() - 1) - loadCount) {
                pe9Var.c();
            }
        }
    }
}
