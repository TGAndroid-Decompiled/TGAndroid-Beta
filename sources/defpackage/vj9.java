package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class vj9 extends mn9 {
    public final byte a;
    public final hk9 b;

    public vj9(hk9 hk9Var, byte b) {
        this.a = b;
        this.b = hk9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        byte b = this.a;
        hk9 hk9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, zn9Var);
                if (!hk9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = cm.M(6.0f);
                    }
                    rect.right = cm.M(4.0f);
                    if (U == hk9Var.e0.b() - 1) {
                        if ((!hk9Var.b0.isEmpty() && !ep7.s1(hk9Var.N).N3()) || hk9Var.n()) {
                            rect.right = cm.M(2.0f);
                            return;
                        } else {
                            rect.right = cm.M(6.0f);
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
                    rect.left = cm.M(8.0f);
                }
                if (U2 == hk9Var.e0.b() - 1) {
                    rect.right = cm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
