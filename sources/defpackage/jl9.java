package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class jl9 extends zo9 {
    public final byte a;
    public final vl9 b;

    public jl9(vl9 vl9Var, byte b) {
        this.a = b;
        this.b = vl9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        byte b = this.a;
        vl9 vl9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, mp9Var);
                if (!vl9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = an.M(6.0f);
                    }
                    rect.right = an.M(4.0f);
                    if (U == vl9Var.e0.b() - 1) {
                        if ((!vl9Var.b0.isEmpty() && !kq7.w1(vl9Var.N).T3()) || vl9Var.n()) {
                            rect.right = an.M(2.0f);
                            return;
                        } else {
                            rect.right = an.M(6.0f);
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
                    rect.left = an.M(8.0f);
                }
                if (U2 == vl9Var.e0.b() - 1) {
                    rect.right = an.M(8.0f);
                    return;
                }
                return;
        }
    }
}
