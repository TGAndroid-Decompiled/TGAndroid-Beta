package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ha5 extends zc9 {
    public final ed5 a;

    public ha5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            zc5 zc5Var = this.a.E1;
            int i2 = zc5Var.H;
            if (S >= i2 && S < zc5Var.I) {
                int i3 = S - i2;
                if (ed5.q5) {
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
