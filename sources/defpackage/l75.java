package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class l75 extends x99 {
    public final ha5 a;

    public l75(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ca5 ca5Var = this.a.I1;
            int i2 = ca5Var.H;
            if (S >= i2 && S < ca5Var.I) {
                int i3 = S - i2;
                if (ha5.u5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = gl.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = gl.M(2.0f);
                } else {
                    rect.left = gl.M(1.0f);
                }
            }
        }
    }
}
