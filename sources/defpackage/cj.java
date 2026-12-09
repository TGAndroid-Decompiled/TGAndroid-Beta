package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final by7 b;
    public final by7 c;
    public final by7 d;

    public cj(Context context, by7 by7Var, by7 by7Var2, by7 by7Var3) {
        super(context);
        this.b = by7Var;
        this.c = by7Var2;
        this.d = by7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = bm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        by7 by7Var = this.b;
        by7Var.setItemCount(i3);
        by7 by7Var2 = this.c;
        by7Var2.setItemCount(i3);
        by7 by7Var3 = this.d;
        by7Var3.setItemCount(i3);
        by7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        by7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        by7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
        this.a = false;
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
