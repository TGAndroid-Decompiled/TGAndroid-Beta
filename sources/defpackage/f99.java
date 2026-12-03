package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f99 extends zc9 {
    public final byte a;
    public final s99 b;

    public f99(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        s99 s99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, md9Var);
                if (!s99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = pl.M(6.0f);
                    }
                    rect.right = pl.M(4.0f);
                    if (S == s99Var.b0.b() - 1) {
                        if ((!s99Var.V.isEmpty() && !ah7.s1(s99Var.K).N3()) || s99Var.n()) {
                            rect.right = pl.M(2.0f);
                            return;
                        } else {
                            rect.right = pl.M(6.0f);
                            return;
                        }
                    }
                    return;
                }
                rect.left = 0;
                rect.right = 0;
                return;
            default:
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = pl.M(8.0f);
                }
                if (S2 == s99Var.b0.b() - 1) {
                    rect.right = pl.M(8.0f);
                    return;
                }
                return;
        }
    }
}
