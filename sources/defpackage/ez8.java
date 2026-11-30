package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class ez8 extends LinearLayout {
    public boolean a;
    public final hz8 b;

    public ez8(hz8 hz8Var, Activity activity) {
        super(activity);
        this.b = hz8Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        hz8 hz8Var = this.b;
        cs7 cs7Var = hz8Var.I;
        cs7 cs7Var2 = hz8Var.H;
        this.a = true;
        Point point = gl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        cs7Var2.setItemCount(i3);
        cs7Var.setItemCount(i3);
        cs7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        cs7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        hz8Var.O = size;
        if (size != 0) {
            hz8Var.c(false);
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
