package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class mk extends LinearLayout {
    public final byte a;
    public boolean b;
    public final h68 c;

    public mk(Context context, h68 h68Var, byte b) {
        super(context);
        this.a = b;
        this.c = h68Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        h68 h68Var = this.c;
        switch (b) {
            case 0:
                lk lkVar = (lk) h68Var;
                this.b = true;
                Point point = cn.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                lkVar.setItemCount(i3);
                lkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                rk rkVar = (rk) h68Var;
                this.b = true;
                Point point2 = cn.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                rkVar.setItemCount(i3);
                rkVar.getLayoutParams().height = cn.M(42.0f) * i3;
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
