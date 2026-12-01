package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class m95 extends ec9 {
    public final jc5 a;

    public m95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sc9 sc9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ec5 ec5Var = this.a.E1;
            int i2 = ec5Var.H;
            if (S >= i2 && S < ec5Var.I) {
                int i3 = S - i2;
                if (jc5.q5) {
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
