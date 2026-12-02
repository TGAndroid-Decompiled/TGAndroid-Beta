package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class v14 extends zc9 {
    public final r44 a;

    public v14(r44 r44Var) {
        this.a = r44Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S = RecyclerView.S(view);
        r44 r44Var = this.a;
        sc9 adapter = r44Var.i0.getAdapter();
        w34 w34Var = r44Var.o0;
        int i = 0;
        if (adapter == w34Var && S == w34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            w34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = ol.M(2.0f);
        x34 x34Var = r44Var.j0;
        w34Var.getClass();
        if (!x34Var.C1(S)) {
            i = ol.M(2.0f);
        }
        rect.right = i;
    }
}
