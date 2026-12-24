package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bj5 extends fp9 {
    public final yl5 a;

    public bj5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int i;
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            tl5 tl5Var = this.a.H1;
            int i2 = tl5Var.K;
            if (U >= i2 && U < tl5Var.L) {
                int i3 = U - i2;
                if (yl5.t5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = cn.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = cn.M(2.0f);
                } else {
                    rect.left = cn.M(1.0f);
                }
            }
        }
    }
}
