package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class tj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final wy7 c;
    public final wy7 d;
    public final wy7 e;

    public tj(Context context, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        wy7 wy7Var = this.c;
        wy7 wy7Var2 = this.d;
        wy7 wy7Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = nm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                wy7Var.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                this.b = true;
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                wy7Var.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }
}
