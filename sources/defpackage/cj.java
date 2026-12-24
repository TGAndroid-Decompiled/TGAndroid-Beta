package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final uz7 b;
    public final uz7 c;
    public final uz7 d;

    public cj(Context context, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3) {
        super(context);
        this.b = uz7Var;
        this.c = uz7Var2;
        this.d = uz7Var3;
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
        uz7 uz7Var = this.b;
        uz7Var.setItemCount(i3);
        uz7 uz7Var2 = this.c;
        uz7Var2.setItemCount(i3);
        uz7 uz7Var3 = this.d;
        uz7Var3.setItemCount(i3);
        uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        uz7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        uz7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
