package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class dj extends LinearLayout {
    public boolean a;
    public final s48 b;
    public final s48 c;
    public final s48 d;

    public dj(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3) {
        super(context);
        this.b = s48Var;
        this.c = s48Var2;
        this.d = s48Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = cm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        s48 s48Var = this.b;
        s48Var.setItemCount(i3);
        s48 s48Var2 = this.c;
        s48Var2.setItemCount(i3);
        s48 s48Var3 = this.d;
        s48Var3.setItemCount(i3);
        s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
        s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
        s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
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
