package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class cj extends LinearLayout {
    public boolean a;
    public final py7 b;
    public final py7 c;
    public final py7 d;

    public cj(Context context, py7 py7Var, py7 py7Var2, py7 py7Var3) {
        super(context);
        this.b = py7Var;
        this.c = py7Var2;
        this.d = py7Var3;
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
        py7 py7Var = this.b;
        py7Var.setItemCount(i3);
        py7 py7Var2 = this.c;
        py7Var2.setItemCount(i3);
        py7 py7Var3 = this.d;
        py7Var3.setItemCount(i3);
        py7Var.getLayoutParams().height = bm.M(42.0f) * i3;
        py7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
        py7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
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
