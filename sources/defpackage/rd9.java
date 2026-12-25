package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class rd9 extends LinearLayout {
    public boolean a;
    public final ud9 b;

    public rd9(ud9 ud9Var, Activity activity) {
        super(activity);
        this.b = ud9Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        ud9 ud9Var = this.b;
        t58 t58Var = ud9Var.L;
        t58 t58Var2 = ud9Var.K;
        this.a = true;
        Point point = cn.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        t58Var2.setItemCount(i3);
        t58Var.setItemCount(i3);
        t58Var2.getLayoutParams().height = cn.M(54.0f) * i3;
        t58Var.getLayoutParams().height = cn.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        ud9Var.R = size;
        if (size != 0) {
            ud9Var.c(false);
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
