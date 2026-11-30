package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class j79 extends db9 {
    public final byte a;
    public final w79 b;

    public j79(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        byte b = this.a;
        w79 w79Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, rb9Var);
                if (!w79Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = hl.M(6.0f);
                    }
                    rect.right = hl.M(4.0f);
                    if (S == w79Var.b0.b() - 1) {
                        if ((!w79Var.V.isEmpty() && !ef7.s1(w79Var.K).M3()) || w79Var.n()) {
                            rect.right = hl.M(2.0f);
                            return;
                        } else {
                            rect.right = hl.M(6.0f);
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
                    rect.left = hl.M(8.0f);
                }
                if (S2 == w79Var.b0.b() - 1) {
                    rect.right = hl.M(8.0f);
                    return;
                }
                return;
        }
    }
}
