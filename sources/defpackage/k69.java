package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class k69 extends ga9 {
    public final byte a;
    public final x69 b;

    public k69(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        byte b = this.a;
        x69 x69Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, ua9Var);
                if (!x69Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = hm.L(6.0f);
                    }
                    rect.right = hm.L(4.0f);
                    if (S == x69Var.b0.b() - 1) {
                        if ((!x69Var.V.isEmpty() && !ye7.t1(x69Var.K).N3()) || x69Var.n()) {
                            rect.right = hm.L(2.0f);
                            return;
                        } else {
                            rect.right = hm.L(6.0f);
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
                    rect.left = hm.L(8.0f);
                }
                if (S2 == x69Var.b0.b() - 1) {
                    rect.right = hm.L(8.0f);
                    return;
                }
                return;
        }
    }
}
