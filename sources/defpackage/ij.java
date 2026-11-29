package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ij extends LinearLayout {
    public boolean a;
    public final ns7 b;
    public final ns7 c;
    public final ns7 d;

    public ij(Context context, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3) {
        super(context);
        this.b = ns7Var;
        this.c = ns7Var2;
        this.d = ns7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = hm.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ns7 ns7Var = this.b;
        ns7Var.setItemCount(i3);
        ns7 ns7Var2 = this.c;
        ns7Var2.setItemCount(i3);
        ns7 ns7Var3 = this.d;
        ns7Var3.setItemCount(i3);
        ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
        ns7Var2.getLayoutParams().height = hm.L(42.0f) * i3;
        ns7Var3.getLayoutParams().height = hm.L(42.0f) * i3;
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
