package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class pl9 extends fp9 {
    public final byte a;
    public final bm9 b;

    public pl9(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        byte b = this.a;
        bm9 bm9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, sp9Var);
                if (!bm9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = cn.M(6.0f);
                    }
                    rect.right = cn.M(4.0f);
                    if (U == bm9Var.e0.b() - 1) {
                        if ((!bm9Var.b0.isEmpty() && !pq7.v1(bm9Var.N).R3()) || bm9Var.n()) {
                            rect.right = cn.M(2.0f);
                            return;
                        } else {
                            rect.right = cn.M(6.0f);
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
                    rect.left = cn.M(8.0f);
                }
                if (U2 == bm9Var.e0.b() - 1) {
                    rect.right = cn.M(8.0f);
                    return;
                }
                return;
        }
    }
}
