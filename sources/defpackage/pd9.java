package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pd9 extends sh9 {
    public final xb6 a;
    public final vd9 b;

    public pd9(vd9 vd9Var, xb6 xb6Var) {
        this.b = vd9Var;
        this.a = xb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        vd9 vd9Var = this.b;
        if (vd9Var.x && vd9Var.y && !vd9Var.w) {
            int M0 = this.a.M0();
            loadCount = vd9Var.getLoadCount();
            if (M0 >= (vd9Var.f.b() - 1) - loadCount) {
                vd9Var.c();
            }
        }
    }
}
