package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class f99 extends zc9 {
    public final byte a;
    public final r99 b;

    public f99(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        r99 r99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, md9Var);
                if (!r99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = ol.M(6.0f);
                    }
                    rect.right = ol.M(4.0f);
                    if (S == r99Var.b0.b() - 1) {
                        if ((!r99Var.V.isEmpty() && !zg7.s1(r99Var.K).L3()) || r99Var.n()) {
                            rect.right = ol.M(2.0f);
                            return;
                        } else {
                            rect.right = ol.M(6.0f);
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
                    rect.left = ol.M(8.0f);
                }
                if (S2 == r99Var.b0.b() - 1) {
                    rect.right = ol.M(8.0f);
                    return;
                }
                return;
        }
    }
}
