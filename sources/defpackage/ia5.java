package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ia5 extends zc9 {
    public final fd5 a;

    public ia5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ad5 ad5Var = this.a.E1;
            int i2 = ad5Var.H;
            if (S >= i2 && S < ad5Var.I) {
                int i3 = S - i2;
                if (fd5.q5) {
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
