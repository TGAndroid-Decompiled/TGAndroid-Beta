package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ga5 extends yc9 {
    public final dd5 a;

    public ga5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            yc5 yc5Var = this.a.E1;
            int i2 = yc5Var.H;
            if (S >= i2 && S < yc5Var.I) {
                int i3 = S - i2;
                if (dd5.q5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = ol.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = ol.M(2.0f);
                } else {
                    rect.left = ol.M(1.0f);
                }
            }
        }
    }
}
