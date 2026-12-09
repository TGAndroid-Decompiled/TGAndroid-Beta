package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bc9 extends sf9 {
    public final byte a;
    public final nc9 b;

    public bc9(nc9 nc9Var, byte b) {
        this.a = b;
        this.b = nc9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        byte b = this.a;
        nc9 nc9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, fg9Var);
                if (!nc9Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (S == nc9Var.b0.b() - 1) {
                        if ((!nc9Var.V.isEmpty() && !xi7.s1(nc9Var.K).N3()) || nc9Var.n()) {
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
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (S2 == nc9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
