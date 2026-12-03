package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class qi extends LinearLayout {
    public boolean a;
    public final fv7 b;
    public final fv7 c;
    public final fv7 d;

    public qi(Context context, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        super(context);
        this.b = fv7Var;
        this.c = fv7Var2;
        this.d = fv7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = pl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(i3);
        fv7 fv7Var2 = this.c;
        fv7Var2.setItemCount(i3);
        fv7 fv7Var3 = this.d;
        fv7Var3.setItemCount(i3);
        fv7Var.getLayoutParams().height = pl.M(42.0f) * i3;
        fv7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
        fv7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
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
