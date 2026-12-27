package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class st0 extends i1b {
    public final yt0 u3;

    public st0(yt0 yt0Var, Context context) {
        super(context, null);
        this.u3 = yt0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        yt0 yt0Var = this.u3;
        xh5 xh5Var = yt0Var.h;
        vt0 vt0Var = yt0Var.I;
        int i3 = 0;
        if (yt0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        vt0Var.setVisibility(i);
        if (xh5Var != null && xh5Var.g()) {
            zh5 zh5Var = xh5Var.c;
            int c = zh5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((zh5Var.q(c) ? 1 : 0) + (((zh5Var.k ? 1 : 0) + zh5Var.l) + (zh5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * zh5Var.F) + zh5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = zh5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = zh5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((zh5Var.q(c2) ? 1 : 0) + (((zh5Var.k ? 1 : 0) + zh5Var.l) + (zh5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * zh5Var.F) + zh5Var.a(1);
            if (i3 > 0) {
                f3 = zh5Var.D;
            }
            f = ((((a2 - f3) - f4) * zh5Var.G) + f4) - getPaddingTop();
        } else {
            int i4 = 0;
            while (i3 < getChildCount()) {
                int bottom = getChildAt(i3).getBottom() - getPaddingTop();
                if (bottom > i4) {
                    i4 = bottom;
                }
                i3++;
            }
            f = i4;
        }
        vt0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yt0 yt0Var = this.u3;
        xh5 xh5Var = yt0Var.h;
        if (xh5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            xh5Var.c();
        }
        yt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
