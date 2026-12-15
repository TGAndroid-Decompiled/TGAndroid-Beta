package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final ly7 b;
    public final ly7 c;
    public final ly7 d;

    public cj(Context context, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3) {
        super(context);
        this.b = ly7Var;
        this.c = ly7Var2;
        this.d = ly7Var3;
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
        ly7 ly7Var = this.b;
        ly7Var.setItemCount(i3);
        ly7 ly7Var2 = this.c;
        ly7Var2.setItemCount(i3);
        ly7 ly7Var3 = this.d;
        ly7Var3.setItemCount(i3);
        ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        ly7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        ly7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
