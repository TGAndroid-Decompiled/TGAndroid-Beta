package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class s77 extends sf9 {
    public final t77 a;

    public s77(t77 t77Var) {
        this.a = t77Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        tf9 layoutManager = recyclerView.getLayoutManager();
        u77 u77Var = this.a.k3;
        if (layoutManager == u77Var.d && (S = RecyclerView.S(view)) != 0 && !u77Var.f.N()) {
            if (u77Var.f.I() == null && u77Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                S--;
                n77 n77Var = u77Var.d;
                n77Var.z1();
                if (S > n77Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!u77Var.d.C1(S)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
