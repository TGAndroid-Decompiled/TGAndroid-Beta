package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class hi extends LinearLayout {
    public boolean a;
    public final lu7 b;
    public final lu7 c;
    public final lu7 d;

    public hi(Context context, lu7 lu7Var, lu7 lu7Var2, lu7 lu7Var3) {
        super(context);
        this.b = lu7Var;
        this.c = lu7Var2;
        this.d = lu7Var3;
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
        lu7 lu7Var = this.b;
        lu7Var.setItemCount(i3);
        lu7 lu7Var2 = this.c;
        lu7Var2.setItemCount(i3);
        lu7 lu7Var3 = this.d;
        lu7Var3.setItemCount(i3);
        lu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
        lu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
        lu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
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
