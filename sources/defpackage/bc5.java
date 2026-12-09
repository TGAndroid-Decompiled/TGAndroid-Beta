package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bc5 extends sf9 {
    public final xe5 a;

    public bc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            se5 se5Var = this.a.E1;
            int i2 = se5Var.H;
            if (S >= i2 && S < se5Var.I) {
                int i3 = S - i2;
                if (xe5.q5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = bm.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = bm.M(2.0f);
                } else {
                    rect.left = bm.M(1.0f);
                }
            }
        }
    }
}
