package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class bj extends LinearLayout {
    public boolean a;
    public final ox7 b;
    public final ox7 c;
    public final ox7 d;

    public bj(Context context, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        super(context);
        this.b = ox7Var;
        this.c = ox7Var2;
        this.d = ox7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = am.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ox7 ox7Var = this.b;
        ox7Var.setItemCount(i3);
        ox7 ox7Var2 = this.c;
        ox7Var2.setItemCount(i3);
        ox7 ox7Var3 = this.d;
        ox7Var3.setItemCount(i3);
        ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
        ox7Var2.getLayoutParams().height = am.M(42.0f) * i3;
        ox7Var3.getLayoutParams().height = am.M(42.0f) * i3;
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
