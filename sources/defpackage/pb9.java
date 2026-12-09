package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pb9 extends yf9 {
    public final ra6 a;
    public final vb9 b;

    public pb9(vb9 vb9Var, ra6 ra6Var) {
        this.b = vb9Var;
        this.a = ra6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        vb9 vb9Var = this.b;
        if (vb9Var.x && vb9Var.y && !vb9Var.w) {
            int M0 = this.a.M0();
            loadCount = vb9Var.getLoadCount();
            if (M0 >= (vb9Var.f.b() - 1) - loadCount) {
                vb9Var.c();
            }
        }
    }
}
