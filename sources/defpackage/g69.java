package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class g69 extends LinearLayout {
    public boolean a;
    public final j69 b;

    public g69(j69 j69Var, Activity activity) {
        super(activity);
        this.b = j69Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        j69 j69Var = this.b;
        ry7 ry7Var = j69Var.I;
        ry7 ry7Var2 = j69Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ry7Var2.setItemCount(i3);
        ry7Var.setItemCount(i3);
        ry7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        ry7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        j69Var.O = size;
        if (size != 0) {
            j69Var.c(false);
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
