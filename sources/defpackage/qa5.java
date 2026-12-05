package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class qa5 extends ee9 {
    public final nd5 a;

    public qa5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            id5 id5Var = this.a.E1;
            int i2 = id5Var.H;
            if (S >= i2 && S < id5Var.I) {
                int i3 = S - i2;
                if (nd5.q5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = pl.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = pl.M(2.0f);
                } else {
                    rect.left = pl.M(1.0f);
                }
            }
        }
    }
}
