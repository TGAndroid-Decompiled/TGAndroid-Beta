package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class hi extends LinearLayout {
    public boolean a;
    public final pu7 b;
    public final pu7 c;
    public final pu7 d;

    public hi(Context context, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3) {
        super(context);
        this.b = pu7Var;
        this.c = pu7Var2;
        this.d = pu7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = gl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        pu7 pu7Var = this.b;
        pu7Var.setItemCount(i3);
        pu7 pu7Var2 = this.c;
        pu7Var2.setItemCount(i3);
        pu7 pu7Var3 = this.d;
        pu7Var3.setItemCount(i3);
        pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        pu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        pu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
