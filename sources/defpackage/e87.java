package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class e87 extends og9 {
    public final f87 a;

    public e87(f87 f87Var) {
        this.a = f87Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int T;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        pg9 layoutManager = recyclerView.getLayoutManager();
        g87 g87Var = this.a.k3;
        if (layoutManager == g87Var.d && (T = RecyclerView.T(view)) != 0 && !g87Var.f.N()) {
            if (g87Var.f.I() == null && g87Var.f.V == null) {
                rect.top = bm.M(2.0f);
            } else {
                T--;
                z77 z77Var = g87Var.d;
                z77Var.z1();
                if (T > z77Var.U) {
                    rect.top = bm.M(2.0f);
                }
            }
            if (!g87Var.d.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        }
    }
}
