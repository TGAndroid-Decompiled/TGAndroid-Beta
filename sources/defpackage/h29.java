package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class h29 extends LinearLayout {
    public boolean a;
    public final k29 b;

    public h29(k29 k29Var, Activity activity) {
        super(activity);
        this.b = k29Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        k29 k29Var = this.b;
        ev7 ev7Var = k29Var.I;
        ev7 ev7Var2 = k29Var.H;
        this.a = true;
        Point point = ol.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ev7Var2.setItemCount(i3);
        ev7Var.setItemCount(i3);
        ev7Var2.getLayoutParams().height = ol.M(54.0f) * i3;
        ev7Var.getLayoutParams().height = ol.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        k29Var.O = size;
        if (size != 0) {
            k29Var.c(false);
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
