package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ii extends LinearLayout {
    public boolean a;
    public final kt7 b;
    public final kt7 c;
    public final kt7 d;

    public ii(Context context, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3) {
        super(context);
        this.b = kt7Var;
        this.c = kt7Var2;
        this.d = kt7Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = hl.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        kt7 kt7Var = this.b;
        kt7Var.setItemCount(i3);
        kt7 kt7Var2 = this.c;
        kt7Var2.setItemCount(i3);
        kt7 kt7Var3 = this.d;
        kt7Var3.setItemCount(i3);
        kt7Var.getLayoutParams().height = hl.M(42.0f) * i3;
        kt7Var2.getLayoutParams().height = hl.M(42.0f) * i3;
        kt7Var3.getLayoutParams().height = hl.M(42.0f) * i3;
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
