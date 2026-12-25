package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dk9 extends lo9 {
    public final bi6 a;
    public final jk9 b;

    public dk9(jk9 jk9Var, bi6 bi6Var) {
        this.b = jk9Var;
        this.a = bi6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        jk9 jk9Var = this.b;
        if (jk9Var.x && jk9Var.y && !jk9Var.w) {
            int M0 = this.a.M0();
            loadCount = jk9Var.getLoadCount();
            if (M0 >= (jk9Var.f.b() - 1) - loadCount) {
                jk9Var.c();
            }
        }
    }
}
