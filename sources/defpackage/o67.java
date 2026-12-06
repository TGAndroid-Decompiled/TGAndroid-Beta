package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class o67 extends oe9 {
    public final p67 a;

    public o67(p67 p67Var) {
        this.a = p67Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        pe9 layoutManager = recyclerView.getLayoutManager();
        q67 q67Var = this.a.k3;
        if (layoutManager == q67Var.d && (S = RecyclerView.S(view)) != 0 && !q67Var.f.N()) {
            if (q67Var.f.I() == null && q67Var.f.V == null) {
                rect.top = ul.M(2.0f);
            } else {
                S--;
                j67 j67Var = q67Var.d;
                j67Var.z1();
                if (S > j67Var.U) {
                    rect.top = ul.M(2.0f);
                }
            }
            if (!q67Var.d.C1(S)) {
                i = ul.M(2.0f);
            }
            rect.right = i;
        }
    }
}
