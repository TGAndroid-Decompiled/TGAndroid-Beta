package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class v64 extends fp9 {
    public final p94 a;

    public v64(p94 p94Var) {
        this.a = p94Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int U = RecyclerView.U(view);
        p94 p94Var = this.a;
        zo9 adapter = p94Var.l0.getAdapter();
        u84 u84Var = p94Var.r0;
        int i = 0;
        if (adapter == u84Var && U == u84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            u84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cn.M(2.0f);
        v84 v84Var = p94Var.m0;
        u84Var.getClass();
        if (!v84Var.C1(U)) {
            i = cn.M(2.0f);
        }
        rect.right = i;
    }
}
