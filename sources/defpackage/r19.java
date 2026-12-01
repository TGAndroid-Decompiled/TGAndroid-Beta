package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class r19 extends LinearLayout {
    public boolean a;
    public final u19 b;

    public r19(u19 u19Var, Activity activity) {
        super(activity);
        this.b = u19Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        u19 u19Var = this.b;
        pu7 pu7Var = u19Var.I;
        pu7 pu7Var2 = u19Var.H;
        this.a = true;
        Point point = gl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        pu7Var2.setItemCount(i3);
        pu7Var.setItemCount(i3);
        pu7Var2.getLayoutParams().height = gl.M(54.0f) * i3;
        pu7Var.getLayoutParams().height = gl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        u19Var.O = size;
        if (size != 0) {
            u19Var.c(false);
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
