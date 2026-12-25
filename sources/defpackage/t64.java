package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class t64 extends fo9 {
    public final n94 a;

    public t64(n94 n94Var) {
        this.a = n94Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int U = RecyclerView.U(view);
        n94 n94Var = this.a;
        zn9 adapter = n94Var.l0.getAdapter();
        s84 s84Var = n94Var.r0;
        int i = 0;
        if (adapter == s84Var && U == s84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            s84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cn.M(2.0f);
        t84 t84Var = n94Var.m0;
        s84Var.getClass();
        if (!t84Var.C1(U)) {
            i = cn.M(2.0f);
        }
        rect.right = i;
    }
}
