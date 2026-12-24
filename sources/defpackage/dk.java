package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class dk extends LinearLayout {
    public boolean a;
    public final h68 b;
    public final h68 c;
    public final h68 d;

    public dk(Context context, h68 h68Var, h68 h68Var2, h68 h68Var3) {
        super(context);
        this.b = h68Var;
        this.c = h68Var2;
        this.d = h68Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = cn.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        h68 h68Var = this.b;
        h68Var.setItemCount(i3);
        h68 h68Var2 = this.c;
        h68Var2.setItemCount(i3);
        h68 h68Var3 = this.d;
        h68Var3.setItemCount(i3);
        h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
        h68Var2.getLayoutParams().height = cn.M(42.0f) * i3;
        h68Var3.getLayoutParams().height = cn.M(42.0f) * i3;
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
