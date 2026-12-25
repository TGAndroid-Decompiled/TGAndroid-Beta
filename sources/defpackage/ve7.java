package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ve7 extends fo9 {
    public final we7 a;

    public ve7(we7 we7Var) {
        this.a = we7Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int U;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        go9 layoutManager = recyclerView.getLayoutManager();
        xe7 xe7Var = this.a.m3;
        if (layoutManager == xe7Var.d && (U = RecyclerView.U(view)) != 0 && !xe7Var.f.N()) {
            if (xe7Var.f.I() == null && xe7Var.f.Y == null) {
                rect.top = cn.M(2.0f);
            } else {
                U--;
                qe7 qe7Var = xe7Var.d;
                qe7Var.z1();
                if (U > qe7Var.U) {
                    rect.top = cn.M(2.0f);
                }
            }
            if (!xe7Var.d.C1(U)) {
                i = cn.M(2.0f);
            }
            rect.right = i;
        }
    }
}
