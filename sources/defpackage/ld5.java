package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ld5 extends mi9 {
    public final jg5 a;

    public ld5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int i;
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            eg5 eg5Var = this.a.E1;
            int i2 = eg5Var.H;
            if (U >= i2 && U < eg5Var.I) {
                int i3 = U - i2;
                if (jg5.q5) {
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
