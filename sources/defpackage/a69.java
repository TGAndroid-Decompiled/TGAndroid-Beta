package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class a69 extends LinearLayout {
    public boolean a;
    public final d69 b;

    public a69(d69 d69Var, Activity activity) {
        super(activity);
        this.b = d69Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        d69 d69Var = this.b;
        ly7 ly7Var = d69Var.I;
        ly7 ly7Var2 = d69Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ly7Var2.setItemCount(i3);
        ly7Var.setItemCount(i3);
        ly7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        ly7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        d69Var.O = size;
        if (size != 0) {
            d69Var.c(false);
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
