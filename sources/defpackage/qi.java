package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class qi extends LinearLayout {
    public boolean a;
    public final pw7 b;
    public final pw7 c;
    public final pw7 d;

    public qi(Context context, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3) {
        super(context);
        this.b = pw7Var;
        this.c = pw7Var2;
        this.d = pw7Var3;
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
        pw7 pw7Var = this.b;
        pw7Var.setItemCount(i3);
        pw7 pw7Var2 = this.c;
        pw7Var2.setItemCount(i3);
        pw7 pw7Var3 = this.d;
        pw7Var3.setItemCount(i3);
        pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
        pw7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
        pw7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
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
