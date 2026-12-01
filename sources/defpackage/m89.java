package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class m89 extends hc9 {
    public final byte a;
    public final y89 b;

    public m89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, vc9Var);
                if (!y89Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = gl.M(6.0f);
                    }
                    rect.right = gl.M(4.0f);
                    if (S == y89Var.b0.b() - 1) {
                        if ((!y89Var.V.isEmpty() && !fg7.s1(y89Var.K).M3()) || y89Var.n()) {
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
                if (S2 == y89Var.b0.b() - 1) {
                    rect.right = gl.M(8.0f);
                    return;
                }
                return;
        }
    }
}
