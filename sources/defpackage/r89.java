package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class r89 extends ed9 {
    public final u86 a;
    public final x89 b;

    public r89(x89 x89Var, u86 u86Var) {
        this.b = x89Var;
        this.a = u86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        x89 x89Var = this.b;
        if (x89Var.x && x89Var.y && !x89Var.w) {
            int M0 = this.a.M0();
            loadCount = x89Var.getLoadCount();
            if (M0 >= (x89Var.f.b() - 1) - loadCount) {
                x89Var.c();
            }
        }
    }
}
