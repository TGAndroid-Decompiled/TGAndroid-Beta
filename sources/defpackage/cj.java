package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final ry7 b;
    public final ry7 c;
    public final ry7 d;

    public cj(Context context, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3) {
        super(context);
        this.b = ry7Var;
        this.c = ry7Var2;
        this.d = ry7Var3;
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
        ry7 ry7Var = this.b;
        ry7Var.setItemCount(i3);
        ry7 ry7Var2 = this.c;
        ry7Var2.setItemCount(i3);
        ry7 ry7Var3 = this.d;
        ry7Var3.setItemCount(i3);
        ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        ry7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        ry7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
