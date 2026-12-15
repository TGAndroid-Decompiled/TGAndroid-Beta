package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f87 extends pg9 {
    public final g87 a;

    public f87(g87 g87Var) {
        this.a = g87Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int T;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        qg9 layoutManager = recyclerView.getLayoutManager();
        h87 h87Var = this.a.k3;
        if (layoutManager == h87Var.d && (T = RecyclerView.T(view)) != 0 && !h87Var.f.N()) {
            if (h87Var.f.I() == null && h87Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                T--;
                a87 a87Var = h87Var.d;
                a87Var.z1();
                if (T > a87Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!h87Var.d.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
