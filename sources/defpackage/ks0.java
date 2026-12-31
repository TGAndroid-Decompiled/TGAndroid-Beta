package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class ks0 extends lla {
    public final qs0 u3;

    public ks0(qs0 qs0Var, Context context) {
        super(context, null);
        this.u3 = qs0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        float f2;
        super.dispatchDraw(canvas);
        qs0 qs0Var = this.u3;
        bb5 bb5Var = qs0Var.h;
        os0 os0Var = qs0Var.I;
        int i3 = 0;
        if (qs0Var.n.b() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        os0Var.setVisibility(i);
        if (bb5Var != null && bb5Var.g()) {
            db5 db5Var = bb5Var.c;
            int c = db5Var.c(0);
            if (c < 1) {
                i2 = 0;
            } else {
                i2 = ((((db5Var.q(c) ? 1 : 0) + (((db5Var.k ? 1 : 0) + db5Var.l) + (db5Var.j ? 1 : 0))) + c) - 1) / c;
            }
            float a = (i2 * db5Var.F) + db5Var.a(0);
            float f3 = 0.0f;
            if (i2 > 0) {
                f2 = db5Var.D;
            } else {
                f2 = 0.0f;
            }
            float f4 = a - f2;
            int c2 = db5Var.c(1);
            if (c2 >= 1) {
                i3 = ((((db5Var.q(c2) ? 1 : 0) + (((db5Var.k ? 1 : 0) + db5Var.l) + (db5Var.j ? 1 : 0))) + c2) - 1) / c2;
            }
            float a2 = (i3 * db5Var.F) + db5Var.a(1);
            if (i3 > 0) {
                f3 = db5Var.D;
            }
            f = ((((a2 - f3) - f4) * db5Var.G) + f4) - getPaddingTop();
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
        os0Var.setTranslationY(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qs0 qs0Var = this.u3;
        bb5 bb5Var = qs0Var.h;
        if (bb5Var != null && getMeasuredWidth() > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth()) {
            bb5Var.c();
        }
        qs0Var.d(View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }
}
