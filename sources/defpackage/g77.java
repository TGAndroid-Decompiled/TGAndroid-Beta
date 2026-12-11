package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class g77 extends jf9 {
    public final h77 a;

    public g77(h77 h77Var) {
        this.a = h77Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        kf9 layoutManager = recyclerView.getLayoutManager();
        i77 i77Var = this.a.k3;
        if (layoutManager == i77Var.d && (S = RecyclerView.S(view)) != 0 && !i77Var.f.N()) {
            if (i77Var.f.I() == null && i77Var.f.V == null) {
                rect.top = am.M(2.0f);
            } else {
                S--;
                b77 b77Var = i77Var.d;
                b77Var.z1();
                if (S > b77Var.U) {
                    rect.top = am.M(2.0f);
                }
            }
            if (!i77Var.d.C1(S)) {
                i = am.M(2.0f);
            }
            rect.right = i;
        }
    }
}
