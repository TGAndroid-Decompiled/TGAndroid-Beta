package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class mj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final s48 c;

    public mj(Context context, s48 s48Var, byte b) {
        super(context);
        this.a = b;
        this.c = s48Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        s48 s48Var = this.c;
        switch (b) {
            case 0:
                lj ljVar = (lj) s48Var;
                this.b = true;
                Point point = cm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ljVar.setItemCount(i3);
                ljVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                rj rjVar = (rj) s48Var;
                this.b = true;
                Point point2 = cm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                rjVar.setItemCount(i3);
                rjVar.getLayoutParams().height = cm.M(42.0f) * i3;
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
