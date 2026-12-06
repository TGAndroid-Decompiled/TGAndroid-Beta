package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class a24 extends oe9 {
    public final w44 a;

    public a24(w44 w44Var) {
        this.a = w44Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int S = RecyclerView.S(view);
        w44 w44Var = this.a;
        ie9 adapter = w44Var.i0.getAdapter();
        b44 b44Var = w44Var.o0;
        int i = 0;
        if (adapter == b44Var && S == b44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            b44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = ul.M(2.0f);
        c44 c44Var = w44Var.j0;
        b44Var.getClass();
        if (!c44Var.C1(S)) {
            i = ul.M(2.0f);
        }
        rect.right = i;
    }
}
