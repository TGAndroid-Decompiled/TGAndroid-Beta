package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class rj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final ns7 c;

    public rj(Context context, ns7 ns7Var, byte b) {
        super(context);
        this.a = b;
        this.c = ns7Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        ns7 ns7Var = this.c;
        switch (b) {
            case 0:
                qj qjVar = (qj) ns7Var;
                this.b = true;
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                qjVar.setItemCount(i3);
                qjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                wj wjVar = (wj) ns7Var;
                this.b = true;
                Point point2 = hm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                wjVar.setItemCount(i3);
                wjVar.getLayoutParams().height = hm.L(42.0f) * i3;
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
