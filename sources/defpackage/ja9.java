package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ja9 extends ue9 {
    public final l96 a;
    public final pa9 b;

    public ja9(pa9 pa9Var, l96 l96Var) {
        this.b = pa9Var;
        this.a = l96Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        pa9 pa9Var = this.b;
        if (pa9Var.x && pa9Var.y && !pa9Var.w) {
            int M0 = this.a.M0();
            loadCount = pa9Var.getLoadCount();
            if (M0 >= (pa9Var.f.b() - 1) - loadCount) {
                pa9Var.c();
            }
        }
    }
}
