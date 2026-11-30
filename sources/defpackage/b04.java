package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class b04 extends x99 {
    public final x24 a;

    public b04(x24 x24Var) {
        this.a = x24Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int S = RecyclerView.S(view);
        x24 x24Var = this.a;
        r99 adapter = x24Var.i0.getAdapter();
        c24 c24Var = x24Var.o0;
        int i = 0;
        if (adapter == c24Var && S == c24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            c24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        d24 d24Var = x24Var.j0;
        c24Var.getClass();
        if (!d24Var.C1(S)) {
            i = gl.M(2.0f);
        }
        rect.right = i;
    }
}
