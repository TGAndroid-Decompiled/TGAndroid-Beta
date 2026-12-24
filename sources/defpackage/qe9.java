package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class qe9 extends LinearLayout {
    public boolean a;
    public final te9 b;

    public qe9(te9 te9Var, Activity activity) {
        super(activity);
        this.b = te9Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        te9 te9Var = this.b;
        h68 h68Var = te9Var.L;
        h68 h68Var2 = te9Var.K;
        this.a = true;
        Point point = cn.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        h68Var2.setItemCount(i3);
        h68Var.setItemCount(i3);
        h68Var2.getLayoutParams().height = cn.M(54.0f) * i3;
        h68Var.getLayoutParams().height = cn.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        te9Var.R = size;
        if (size != 0) {
            te9Var.c(false);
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
