package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class q39 extends LinearLayout {
    public boolean a;
    public final t39 b;

    public q39(t39 t39Var, Activity activity) {
        super(activity);
        this.b = t39Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        t39 t39Var = this.b;
        pw7 pw7Var = t39Var.I;
        pw7 pw7Var2 = t39Var.H;
        this.a = true;
        Point point = pl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        pw7Var2.setItemCount(i3);
        pw7Var.setItemCount(i3);
        pw7Var2.getLayoutParams().height = pl.M(54.0f) * i3;
        pw7Var.getLayoutParams().height = pl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        t39Var.O = size;
        if (size != 0) {
            t39Var.c(false);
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
