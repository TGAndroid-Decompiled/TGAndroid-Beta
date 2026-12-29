package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class us0 extends esa {
    public final bt0 u3;

    public us0(bt0 bt0Var, Context context) {
        super(context, null);
        this.u3 = bt0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        bt0 bt0Var = this.u3;
        vd5 vd5Var = bt0Var.h;
        ys0 ys0Var = bt0Var.I;
        int i3 = 0;
        if (bt0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        ys0Var.setVisibility(i);
        if (vd5Var != null && vd5Var.g()) {
            xd5 xd5Var = vd5Var.c;
            int c = xd5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((xd5Var.q(c) ? 1 : 0) + (((xd5Var.k ? 1 : 0) + xd5Var.l) + (xd5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * xd5Var.F) + xd5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = xd5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = xd5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((xd5Var.q(c2) ? 1 : 0) + (((xd5Var.k ? 1 : 0) + xd5Var.l) + (xd5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * xd5Var.F) + xd5Var.a(1);
            if (i3 > 0) {
                f3 = xd5Var.D;
            }
            f = ((((a2 - f3) - f4) * xd5Var.G) + f4) - getPaddingTop();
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
        ys0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bt0 bt0Var = this.u3;
        vd5 vd5Var = bt0Var.h;
        if (vd5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            vd5Var.c();
        }
        bt0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
