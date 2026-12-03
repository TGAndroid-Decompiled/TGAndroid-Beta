package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class s89 extends fd9 {
    public final w86 a;
    public final y89 b;

    public s89(y89 y89Var, w86 w86Var) {
        this.b = y89Var;
        this.a = w86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        y89 y89Var = this.b;
        if (y89Var.x && y89Var.y && !y89Var.w) {
            int M0 = this.a.M0();
            loadCount = y89Var.getLoadCount();
            if (M0 >= (y89Var.f.b() - 1) - loadCount) {
                y89Var.c();
            }
        }
    }
}
