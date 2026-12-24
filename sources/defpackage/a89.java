package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class a89 extends LinearLayout {
    public boolean a;
    public final d89 b;

    public a89(d89 d89Var, Activity activity) {
        super(activity);
        this.b = d89Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        d89 d89Var = this.b;
        uz7 uz7Var = d89Var.I;
        uz7 uz7Var2 = d89Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        uz7Var2.setItemCount(i3);
        uz7Var.setItemCount(i3);
        uz7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        uz7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        d89Var.O = size;
        if (size != 0) {
            d89Var.c(false);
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
