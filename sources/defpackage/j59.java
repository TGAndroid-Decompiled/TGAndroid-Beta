package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class j59 extends LinearLayout {
    public boolean a;
    public final m59 b;

    public j59(m59 m59Var, Activity activity) {
        super(activity);
        this.b = m59Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        m59 m59Var = this.b;
        by7 by7Var = m59Var.I;
        by7 by7Var2 = m59Var.H;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        by7Var2.setItemCount(i3);
        by7Var.setItemCount(i3);
        by7Var2.getLayoutParams().height = bm.M(54.0f) * i3;
        by7Var.getLayoutParams().height = bm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        m59Var.O = size;
        if (size != 0) {
            m59Var.c(false);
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
