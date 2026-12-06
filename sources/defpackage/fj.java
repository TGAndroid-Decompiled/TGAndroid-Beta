package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class fj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final ww7 c;

    public fj(Context context, ww7 ww7Var, byte b) {
        super(context);
        this.a = b;
        this.c = ww7Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        ww7 ww7Var = this.c;
        switch (b) {
            case 0:
                ej ejVar = (ej) ww7Var;
                this.b = true;
                Point point = ul.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ejVar.setItemCount(i3);
                ejVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                kj kjVar = (kj) ww7Var;
                this.b = true;
                Point point2 = ul.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                kjVar.setItemCount(i3);
                kjVar.getLayoutParams().height = ul.M(42.0f) * i3;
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
