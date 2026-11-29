package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class g85 extends ga9 {
    public final db5 a;

    public g85(db5 db5Var) {
        this.a = db5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ya5 ya5Var = this.a.I1;
            int i2 = ya5Var.H;
            if (S >= i2 && S < ya5Var.I) {
                int i3 = S - i2;
                if (db5.u5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = hm.L(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = hm.L(2.0f);
                } else {
                    rect.left = hm.L(1.0f);
                }
            }
        }
    }
}
