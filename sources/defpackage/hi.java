package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class hi extends LinearLayout {
    public boolean a;
    public final cs7 b;
    public final cs7 c;
    public final cs7 d;

    public hi(Context context, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3) {
        super(context);
        this.b = cs7Var;
        this.c = cs7Var2;
        this.d = cs7Var3;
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
        cs7 cs7Var = this.b;
        cs7Var.setItemCount(i3);
        cs7 cs7Var2 = this.c;
        cs7Var2.setItemCount(i3);
        cs7 cs7Var3 = this.d;
        cs7Var3.setItemCount(i3);
        cs7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        cs7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        cs7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
