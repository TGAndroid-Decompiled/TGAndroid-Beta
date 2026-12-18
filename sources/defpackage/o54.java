package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class o54 extends mn9 {
    public final i84 a;

    public o54(i84 i84Var) {
        this.a = i84Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int U = RecyclerView.U(view);
        i84 i84Var = this.a;
        gn9 adapter = i84Var.l0.getAdapter();
        n74 n74Var = i84Var.r0;
        int i = 0;
        if (adapter == n74Var && U == n74Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            n74Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cm.M(2.0f);
        o74 o74Var = i84Var.m0;
        n74Var.getClass();
        if (!o74Var.C1(U)) {
            i = cm.M(2.0f);
        }
        rect.right = i;
    }
}
