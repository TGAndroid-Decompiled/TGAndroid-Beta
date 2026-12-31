package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class vj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final vv7 c;
    public final vv7 d;
    public final vv7 e;

    public vj(Context context, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        vv7 vv7Var = this.c;
        vv7 vv7Var2 = this.d;
        vv7 vv7Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = pm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                vv7Var.setItemCount(i3);
                vv7Var2.setItemCount(i3);
                vv7Var3.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                this.b = true;
                Point point2 = pm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                vv7Var.setItemCount(i3);
                vv7Var2.setItemCount(i3);
                vv7Var3.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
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
