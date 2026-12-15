package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class b87 extends lg9 {
    public final c87 a;

    public b87(c87 c87Var) {
        this.a = c87Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int T;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        mg9 layoutManager = recyclerView.getLayoutManager();
        d87 d87Var = this.a.k3;
        if (layoutManager == d87Var.d && (T = RecyclerView.T(view)) != 0 && !d87Var.f.N()) {
            if (d87Var.f.I() == null && d87Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                T--;
                w77 w77Var = d87Var.d;
                w77Var.z1();
                if (T > w77Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!d87Var.d.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
