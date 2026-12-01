package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d57 extends ec9 {
    public final e57 a;

    public d57(e57 e57Var) {
        this.a = e57Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        gc9 layoutManager = recyclerView.getLayoutManager();
        f57 f57Var = this.a.j3;
        if (layoutManager == f57Var.d && (S = RecyclerView.S(view)) != 0 && !f57Var.f.N()) {
            if (f57Var.f.I() == null && f57Var.f.V == null) {
                rect.top = gl.M(2.0f);
            } else {
                S--;
                y47 y47Var = f57Var.d;
                y47Var.z1();
                if (S > y47Var.U) {
                    rect.top = gl.M(2.0f);
                }
            }
            if (!f57Var.d.C1(S)) {
                i = gl.M(2.0f);
            }
            rect.right = i;
        }
    }
}
