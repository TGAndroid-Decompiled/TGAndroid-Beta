package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d37 extends x99 {
    public final e37 a;

    public d37(e37 e37Var) {
        this.a = e37Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        y99 layoutManager = recyclerView.getLayoutManager();
        f37 f37Var = this.a.j3;
        if (layoutManager == f37Var.d && (S = RecyclerView.S(view)) != 0 && !f37Var.f.N()) {
            if (f37Var.f.I() == null && f37Var.f.V == null) {
                rect.top = gl.M(2.0f);
            } else {
                S--;
                y27 y27Var = f37Var.d;
                y27Var.z1();
                if (S > y27Var.U) {
                    rect.top = gl.M(2.0f);
                }
            }
            if (!f37Var.d.C1(S)) {
                i = gl.M(2.0f);
            }
            rect.right = i;
        }
    }
}
