package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f24 extends sf9 {
    public final a54 a;

    public f24(a54 a54Var) {
        this.a = a54Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int S = RecyclerView.S(view);
        a54 a54Var = this.a;
        mf9 adapter = a54Var.i0.getAdapter();
        f44 f44Var = a54Var.o0;
        int i = 0;
        if (adapter == f44Var && S == f44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            f44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        g44 g44Var = a54Var.j0;
        f44Var.getClass();
        if (!g44Var.C1(S)) {
            i = bm.M(2.0f);
        }
        rect.right = i;
    }
}
