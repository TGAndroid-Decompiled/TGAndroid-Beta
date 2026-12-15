package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class t24 extends pg9 {
    public final p54 a;

    public t24(p54 p54Var) {
        this.a = p54Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int T = RecyclerView.T(view);
        p54 p54Var = this.a;
        jg9 adapter = p54Var.i0.getAdapter();
        u44 u44Var = p54Var.o0;
        int i = 0;
        if (adapter == u44Var && T == u44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (T == 0) {
            u44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        v44 v44Var = p54Var.j0;
        u44Var.getClass();
        if (!v44Var.C1(T)) {
            i = bm.M(2.0f);
        }
        rect.right = i;
    }
}
