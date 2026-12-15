package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class uc9 extends lg9 {
    public final byte a;
    public final gd9 b;

    public uc9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, yg9Var);
                if (!gd9Var.n()) {
                    int T = RecyclerView.T(view);
                    if (T == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (T == gd9Var.b0.b() - 1) {
                        if ((!gd9Var.V.isEmpty() && !ij7.s1(gd9Var.K).N3()) || gd9Var.n()) {
                            rect.right = bm.M(2.0f);
                            return;
                        } else {
                            rect.right = bm.M(6.0f);
                            return;
                        }
                    }
                    return;
                }
                rect.left = 0;
                rect.right = 0;
                return;
            default:
                int T2 = RecyclerView.T(view);
                if (T2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (T2 == gd9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
