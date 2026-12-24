package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class fs0 extends aua {
    public final ls0 r3;

    public fs0(ls0 ls0Var, Context context) {
        super(context, null);
        this.r3 = ls0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        ls0 ls0Var = this.r3;
        pc5 pc5Var = ls0Var.h;
        is0 is0Var = ls0Var.F;
        int i3 = 0;
        if (ls0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        is0Var.setVisibility(i);
        if (pc5Var != null && pc5Var.g()) {
            rc5 rc5Var = pc5Var.c;
            int c = rc5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((rc5Var.q(c) ? 1 : 0) + (((rc5Var.k ? 1 : 0) + rc5Var.l) + (rc5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * rc5Var.F) + rc5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = rc5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = rc5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((rc5Var.q(c2) ? 1 : 0) + (((rc5Var.k ? 1 : 0) + rc5Var.l) + (rc5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * rc5Var.F) + rc5Var.a(1);
            if (i3 > 0) {
                f3 = rc5Var.D;
            }
            f = ((((a2 - f3) - f4) * rc5Var.G) + f4) - getPaddingTop();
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
        is0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ls0 ls0Var = this.r3;
        pc5 pc5Var = ls0Var.h;
        if (pc5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            pc5Var.c();
        }
        ls0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
