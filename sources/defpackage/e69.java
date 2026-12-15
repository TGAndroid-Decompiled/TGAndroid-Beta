package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class e69 extends LinearLayout {
    public boolean a;
    public final h69 b;

    public e69(h69 h69Var, Activity activity) {
        super(activity);
        this.b = h69Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        h69 h69Var = this.b;
        py7 py7Var = h69Var.I;
        py7 py7Var2 = h69Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        py7Var2.setItemCount(i3);
        py7Var.setItemCount(i3);
        py7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        py7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        h69Var.O = size;
        if (size != 0) {
            h69Var.c(false);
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
