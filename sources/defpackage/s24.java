package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class s24 extends og9 {
    public final o54 a;

    public s24(o54 o54Var) {
        this.a = o54Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int T = RecyclerView.T(view);
        o54 o54Var = this.a;
        ig9 adapter = o54Var.i0.getAdapter();
        t44 t44Var = o54Var.o0;
        int i = 0;
        if (adapter == t44Var && T == t44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (T == 0) {
            t44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        u44 u44Var = o54Var.j0;
        t44Var.getClass();
        if (!u44Var.C1(T)) {
            i = bm.M(2.0f);
        }
        rect.right = i;
    }
}
