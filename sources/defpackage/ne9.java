package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class ne9 extends LinearLayout {
    public boolean a;
    public final qe9 b;

    public ne9(qe9 qe9Var, Activity activity) {
        super(activity);
        this.b = qe9Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        qe9 qe9Var = this.b;
        c68 c68Var = qe9Var.L;
        c68 c68Var2 = qe9Var.K;
        this.a = true;
        Point point = an.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        c68Var2.setItemCount(i3);
        c68Var.setItemCount(i3);
        c68Var2.getLayoutParams().height = an.M(54.0f) * i3;
        c68Var.getLayoutParams().height = an.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        qe9Var.R = size;
        if (size != 0) {
            qe9Var.c(false);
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
