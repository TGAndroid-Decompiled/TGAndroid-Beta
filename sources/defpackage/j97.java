package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class j97 extends mi9 {
    public final k97 a;

    public j97(k97 k97Var) {
        this.a = k97Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int U;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ni9 layoutManager = recyclerView.getLayoutManager();
        l97 l97Var = this.a.j3;
        if (layoutManager == l97Var.d && (U = RecyclerView.U(view)) != 0 && !l97Var.f.N()) {
            if (l97Var.f.I() == null && l97Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                U--;
                e97 e97Var = l97Var.d;
                e97Var.z1();
                if (U > e97Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!l97Var.d.C1(U)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
