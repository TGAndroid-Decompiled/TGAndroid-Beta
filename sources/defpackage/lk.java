package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class lk extends LinearLayout {
    public final byte a;
    public boolean b;
    public final c68 c;

    public lk(Context context, c68 c68Var, byte b) {
        super(context);
        this.a = b;
        this.c = c68Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        c68 c68Var = this.c;
        switch (b) {
            case 0:
                kk kkVar = (kk) c68Var;
                this.b = true;
                Point point = an.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                kkVar.setItemCount(i3);
                kkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                qk qkVar = (qk) c68Var;
                this.b = true;
                Point point2 = an.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                qkVar.setItemCount(i3);
                qkVar.getLayoutParams().height = an.M(42.0f) * i3;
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
