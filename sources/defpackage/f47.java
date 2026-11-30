package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f47 extends db9 {
    public final g47 a;

    public f47(g47 g47Var) {
        this.a = g47Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        fb9 layoutManager = recyclerView.getLayoutManager();
        h47 h47Var = this.a.j3;
        if (layoutManager == h47Var.d && (S = RecyclerView.S(view)) != 0 && !h47Var.f.N()) {
            if (h47Var.f.I() == null && h47Var.f.V == null) {
                rect.top = hl.M(2.0f);
            } else {
                S--;
                a47 a47Var = h47Var.d;
                a47Var.z1();
                if (S > a47Var.U) {
                    rect.top = hl.M(2.0f);
                }
            }
            if (!h47Var.d.C1(S)) {
                i = hl.M(2.0f);
            }
            rect.right = i;
        }
    }
}
