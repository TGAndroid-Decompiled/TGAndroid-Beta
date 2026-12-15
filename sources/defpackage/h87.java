package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class h87 extends rg9 {
    public final i87 a;

    public h87(i87 i87Var) {
        this.a = i87Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int T;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        sg9 layoutManager = recyclerView.getLayoutManager();
        j87 j87Var = this.a.k3;
        if (layoutManager == j87Var.d && (T = RecyclerView.T(view)) != 0 && !j87Var.f.N()) {
            if (j87Var.f.I() == null && j87Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                T--;
                c87 c87Var = j87Var.d;
                c87Var.z1();
                if (T > c87Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!j87Var.d.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
