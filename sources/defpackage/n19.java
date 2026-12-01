package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class n19 extends LinearLayout {
    public boolean a;
    public final q19 b;

    public n19(q19 q19Var, Activity activity) {
        super(activity);
        this.b = q19Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        q19 q19Var = this.b;
        lu7 lu7Var = q19Var.I;
        lu7 lu7Var2 = q19Var.H;
        this.a = true;
        Point point = gl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        lu7Var2.setItemCount(i3);
        lu7Var.setItemCount(i3);
        lu7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        lu7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        q19Var.O = size;
        if (size != 0) {
            q19Var.c(false);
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
