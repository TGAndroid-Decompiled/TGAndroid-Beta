package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class n09 extends LinearLayout {
    public boolean a;
    public final q09 b;

    public n09(q09 q09Var, Activity activity) {
        super(activity);
        this.b = q09Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        q09 q09Var = this.b;
        kt7 kt7Var = q09Var.I;
        kt7 kt7Var2 = q09Var.H;
        this.a = true;
        Point point = hl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        kt7Var2.setItemCount(i3);
        kt7Var.setItemCount(i3);
        kt7Var2.getLayoutParams().height = hl.M(54.0f) * i3;
        kt7Var.getLayoutParams().height = hl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        q09Var.O = size;
        if (size != 0) {
            q09Var.c(false);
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
