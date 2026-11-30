package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class e04 extends db9 {
    public final a34 a;

    public e04(a34 a34Var) {
        this.a = a34Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int S = RecyclerView.S(view);
        a34 a34Var = this.a;
        xa9 adapter = a34Var.i0.getAdapter();
        f24 f24Var = a34Var.o0;
        int i = 0;
        if (adapter == f24Var && S == f24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            f24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = hl.M(2.0f);
        g24 g24Var = a34Var.j0;
        f24Var.getClass();
        if (!g24Var.C1(S)) {
            i = hl.M(2.0f);
        }
        rect.right = i;
    }
}
