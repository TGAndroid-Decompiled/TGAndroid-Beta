package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class d69 extends LinearLayout {
    public boolean a;
    public final g69 b;

    public d69(g69 g69Var, Activity activity) {
        super(activity);
        this.b = g69Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        g69 g69Var = this.b;
        oy7 oy7Var = g69Var.I;
        oy7 oy7Var2 = g69Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        oy7Var2.setItemCount(i3);
        oy7Var.setItemCount(i3);
        oy7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        oy7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        g69Var.O = size;
        if (size != 0) {
            g69Var.c(false);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
