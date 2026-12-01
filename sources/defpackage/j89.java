package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class j89 extends ec9 {
    public final byte a;
    public final w89 b;

    public j89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        byte b = this.a;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, sc9Var);
                if (!w89Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = gl.M(6.0f);
                    }
                    rect.right = gl.M(4.0f);
                    if (S == w89Var.b0.b() - 1) {
                        if ((!w89Var.V.isEmpty() && !fg7.s1(w89Var.K).M3()) || w89Var.n()) {
                            rect.right = gl.M(2.0f);
                            return;
                        } else {
                            rect.right = gl.M(6.0f);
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
                    rect.left = gl.M(8.0f);
                }
                if (S2 == w89Var.b0.b() - 1) {
                    rect.right = gl.M(8.0f);
                    return;
                }
                return;
        }
    }
}
