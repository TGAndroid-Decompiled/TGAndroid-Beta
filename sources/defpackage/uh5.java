package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class uh5 extends mn9 {
    public final rk5 a;

    public uh5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int i;
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            mk5 mk5Var = this.a.H1;
            int i2 = mk5Var.K;
            if (U >= i2 && U < mk5Var.L) {
                int i3 = U - i2;
                if (rk5.t5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = cm.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = cm.M(2.0f);
                } else {
                    rect.left = cm.M(1.0f);
                }
            }
        }
    }
}
