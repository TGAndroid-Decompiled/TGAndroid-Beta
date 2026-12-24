package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dl9 extends lp9 {
    public final di6 a;
    public final jl9 b;

    public dl9(jl9 jl9Var, di6 di6Var) {
        this.b = jl9Var;
        this.a = di6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        jl9 jl9Var = this.b;
        if (jl9Var.x && jl9Var.y && !jl9Var.w) {
            int M0 = this.a.M0();
            loadCount = jl9Var.getLoadCount();
            if (M0 >= (jl9Var.f.b() - 1) - loadCount) {
                jl9Var.c();
            }
        }
    }
}
