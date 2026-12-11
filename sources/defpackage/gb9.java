package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gb9 extends pf9 {
    public final pa6 a;
    public final mb9 b;

    public gb9(mb9 mb9Var, pa6 pa6Var) {
        this.b = mb9Var;
        this.a = pa6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        mb9 mb9Var = this.b;
        if (mb9Var.x && mb9Var.y && !mb9Var.w) {
            int M0 = this.a.M0();
            loadCount = mb9Var.getLoadCount();
            if (M0 >= (mb9Var.f.b() - 1) - loadCount) {
                mb9Var.c();
            }
        }
    }
}
