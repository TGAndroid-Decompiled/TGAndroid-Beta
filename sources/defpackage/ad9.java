package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ad9 extends rg9 {
    public final byte a;
    public final md9 b;

    public ad9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, eh9Var);
                if (!md9Var.n()) {
                    int T = RecyclerView.T(view);
                    if (T == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (T == md9Var.b0.b() - 1) {
                        if ((!md9Var.V.isEmpty() && !oj7.s1(md9Var.K).N3()) || md9Var.n()) {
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
                if (T2 == md9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
