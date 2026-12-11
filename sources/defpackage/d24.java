package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d24 extends jf9 {
    public final y44 a;

    public d24(y44 y44Var) {
        this.a = y44Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int S = RecyclerView.S(view);
        y44 y44Var = this.a;
        df9 adapter = y44Var.i0.getAdapter();
        d44 d44Var = y44Var.o0;
        int i = 0;
        if (adapter == d44Var && S == d44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            d44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = am.M(2.0f);
        e44 e44Var = y44Var.j0;
        d44Var.getClass();
        if (!e44Var.C1(S)) {
            i = am.M(2.0f);
        }
        rect.right = i;
    }
}
