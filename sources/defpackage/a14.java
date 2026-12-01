package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class a14 extends ec9 {
    public final w34 a;

    public a14(w34 w34Var) {
        this.a = w34Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        int S = RecyclerView.S(view);
        w34 w34Var = this.a;
        yb9 adapter = w34Var.i0.getAdapter();
        b34 b34Var = w34Var.o0;
        int i = 0;
        if (adapter == b34Var && S == b34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            b34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        c34 c34Var = w34Var.j0;
        b34Var.getClass();
        if (!c34Var.C1(S)) {
            i = gl.M(2.0f);
        }
        rect.right = i;
    }
}
