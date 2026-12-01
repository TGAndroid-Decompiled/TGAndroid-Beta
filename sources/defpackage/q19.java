package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class q19 extends LinearLayout {
    public boolean a;
    public final t19 b;

    public q19(t19 t19Var, Activity activity) {
        super(activity);
        this.b = t19Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        t19 t19Var = this.b;
        ou7 ou7Var = t19Var.I;
        ou7 ou7Var2 = t19Var.H;
        this.a = true;
        Point point = gl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ou7Var2.setItemCount(i3);
        ou7Var.setItemCount(i3);
        ou7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        ou7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        t19Var.O = size;
        if (size != 0) {
            t19Var.c(false);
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
