package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class b14 extends hc9 {
    public final x34 a;

    public b14(x34 x34Var) {
        this.a = x34Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        int S = RecyclerView.S(view);
        x34 x34Var = this.a;
        bc9 adapter = x34Var.i0.getAdapter();
        c34 c34Var = x34Var.o0;
        int i = 0;
        if (adapter == c34Var && S == c34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            c34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        d34 d34Var = x34Var.j0;
        c34Var.getClass();
        if (!d34Var.C1(S)) {
            i = gl.M(2.0f);
        }
        rect.right = i;
    }
}
