package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class nz8 extends LinearLayout {
    public boolean a;
    public final qz8 b;

    public nz8(qz8 qz8Var, Activity activity) {
        super(activity);
        this.b = qz8Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        qz8 qz8Var = this.b;
        ns7 ns7Var = qz8Var.I;
        ns7 ns7Var2 = qz8Var.H;
        this.a = true;
        Point point = hm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ns7Var2.setItemCount(i3);
        ns7Var.setItemCount(i3);
        ns7Var2.getLayoutParams().height = hm.L(54.0f) * i3;
        ns7Var.getLayoutParams().height = hm.L(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        qz8Var.O = size;
        if (size != 0) {
            qz8Var.c(false);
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
