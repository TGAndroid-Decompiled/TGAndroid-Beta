package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class q24 extends lg9 {
    public final m54 a;

    public q24(m54 m54Var) {
        this.a = m54Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int T = RecyclerView.T(view);
        m54 m54Var = this.a;
        fg9 adapter = m54Var.i0.getAdapter();
        r44 r44Var = m54Var.o0;
        int i = 0;
        if (adapter == r44Var && T == r44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (T == 0) {
            r44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        s44 s44Var = m54Var.j0;
        r44Var.getClass();
        if (!s44Var.C1(T)) {
            i = bm.M(2.0f);
        }
        rect.right = i;
    }
}
