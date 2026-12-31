package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class q89 extends bc9 {
    public final byte a;
    public final c99 b;

    public q89(c99 c99Var, byte b) {
        this.a = b;
        this.b = c99Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        byte b = this.a;
        c99 c99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, oc9Var);
                if (!c99Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = pm.M(6.0f);
                    }
                    rect.right = pm.M(4.0f);
                    if (U == c99Var.e0.b() - 1) {
                        if ((!c99Var.b0.isEmpty() && !gg7.w1(c99Var.N).R3()) || c99Var.n()) {
                            rect.right = pm.M(2.0f);
                            return;
                        } else {
                            rect.right = pm.M(6.0f);
                            return;
                        }
                    }
                    return;
                }
                rect.left = 0;
                rect.right = 0;
                return;
            default:
                int U2 = RecyclerView.U(view);
                if (U2 == 0) {
                    rect.left = pm.M(8.0f);
                }
                if (U2 == c99Var.e0.b() - 1) {
                    rect.right = pm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
