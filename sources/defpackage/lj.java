package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class lj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final uz7 c;

    public lj(Context context, uz7 uz7Var, byte b) {
        super(context);
        this.a = b;
        this.c = uz7Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        uz7 uz7Var = this.c;
        switch (b) {
            case 0:
                kj kjVar = (kj) uz7Var;
                this.b = true;
                Point point = bm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                kjVar.setItemCount(i3);
                kjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                qj qjVar = (qj) uz7Var;
                this.b = true;
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                qjVar.setItemCount(i3);
                qjVar.getLayoutParams().height = bm.M(42.0f) * i3;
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
