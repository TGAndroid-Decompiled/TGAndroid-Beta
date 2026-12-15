package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final oy7 b;
    public final oy7 c;
    public final oy7 d;

    public cj(Context context, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3) {
        super(context);
        this.b = oy7Var;
        this.c = oy7Var2;
        this.d = oy7Var3;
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
        oy7 oy7Var = this.b;
        oy7Var.setItemCount(i3);
        oy7 oy7Var2 = this.c;
        oy7Var2.setItemCount(i3);
        oy7 oy7Var3 = this.d;
        oy7Var3.setItemCount(i3);
        oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        oy7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        oy7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
