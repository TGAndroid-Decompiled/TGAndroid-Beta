package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class si5 extends zo9 {
    public final pl5 a;

    public si5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int i;
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            kl5 kl5Var = this.a.H1;
            int i2 = kl5Var.K;
            if (U >= i2 && U < kl5Var.L) {
                int i3 = U - i2;
                if (pl5.t5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = an.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = an.M(2.0f);
                } else {
                    rect.left = an.M(1.0f);
                }
            }
        }
    }
}
