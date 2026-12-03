package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;
public final class i29 extends LinearLayout {
    public boolean a;
    public final l29 b;

    public i29(l29 l29Var, Activity activity) {
        super(activity);
        this.b = l29Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        l29 l29Var = this.b;
        fv7 fv7Var = l29Var.I;
        fv7 fv7Var2 = l29Var.H;
        this.a = true;
        Point point = pl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        fv7Var2.setItemCount(i3);
        fv7Var.setItemCount(i3);
        fv7Var2.getLayoutParams().height = pl.M(54.0f) * i3;
        fv7Var.getLayoutParams().height = pl.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        l29Var.O = size;
        if (size != 0) {
            l29Var.c(false);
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
