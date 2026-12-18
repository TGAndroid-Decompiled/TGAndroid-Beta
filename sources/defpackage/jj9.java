package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class jj9 extends sn9 {
    public final ug6 a;
    public final pj9 b;

    public jj9(pj9 pj9Var, ug6 ug6Var) {
        this.b = pj9Var;
        this.a = ug6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pj9 pj9Var = this.b;
        if (pj9Var.x && pj9Var.y && !pj9Var.w) {
            int M0 = this.a.M0();
            loadCount = pj9Var.getLoadCount();
            if (M0 >= (pj9Var.f.b() - 1) - loadCount) {
                pj9Var.c();
            }
        }
    }
}
