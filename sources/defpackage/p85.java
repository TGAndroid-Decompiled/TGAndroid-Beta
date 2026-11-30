package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class p85 extends db9 {
    public final lb5 a;

    public p85(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            gb5 gb5Var = this.a.I1;
            int i2 = gb5Var.H;
            if (S >= i2 && S < gb5Var.I) {
                int i3 = S - i2;
                if (lb5.u5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = hl.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = hl.M(2.0f);
                } else {
                    rect.left = hl.M(1.0f);
                }
            }
        }
    }
}
