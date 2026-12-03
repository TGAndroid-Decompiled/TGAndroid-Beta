package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class pi extends LinearLayout {
    public boolean a;
    public final ev7 b;
    public final ev7 c;
    public final ev7 d;

    public pi(Context context, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3) {
        super(context);
        this.b = ev7Var;
        this.c = ev7Var2;
        this.d = ev7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = ol.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ev7 ev7Var = this.b;
        ev7Var.setItemCount(i3);
        ev7 ev7Var2 = this.c;
        ev7Var2.setItemCount(i3);
        ev7 ev7Var3 = this.d;
        ev7Var3.setItemCount(i3);
        ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
        ev7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
        ev7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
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
