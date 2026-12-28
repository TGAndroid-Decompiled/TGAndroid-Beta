package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class jc9 extends uf9 {
    public final byte a;
    public final vc9 b;

    public jc9(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, hg9Var);
                if (!vc9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = nm.M(6.0f);
                    }
                    rect.right = nm.M(4.0f);
                    if (U == vc9Var.e0.b() - 1) {
                        if ((!vc9Var.b0.isEmpty() && !gj7.w1(vc9Var.N).T3()) || vc9Var.n()) {
                            rect.right = nm.M(2.0f);
                            return;
                        } else {
                            rect.right = nm.M(6.0f);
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
                    rect.left = nm.M(8.0f);
                }
                if (U2 == vc9Var.e0.b() - 1) {
                    rect.right = nm.M(8.0f);
                    return;
                }
                return;
        }
    }
}
