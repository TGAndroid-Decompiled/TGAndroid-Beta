package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ck extends LinearLayout {
    public boolean a;
    public final c68 b;
    public final c68 c;
    public final c68 d;

    public ck(Context context, c68 c68Var, c68 c68Var2, c68 c68Var3) {
        super(context);
        this.b = c68Var;
        this.c = c68Var2;
        this.d = c68Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = an.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        c68 c68Var = this.b;
        c68Var.setItemCount(i3);
        c68 c68Var2 = this.c;
        c68Var2.setItemCount(i3);
        c68 c68Var3 = this.d;
        c68Var3.setItemCount(i3);
        c68Var.getLayoutParams().height = an.M(42.0f) * i3;
        c68Var2.getLayoutParams().height = an.M(42.0f) * i3;
        c68Var3.getLayoutParams().height = an.M(42.0f) * i3;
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
