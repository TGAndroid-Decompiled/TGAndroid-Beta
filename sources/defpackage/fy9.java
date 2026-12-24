package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;
public final class fy9 extends HorizontalScrollView {
    public final b73 a;
    public final io b;
    public final io c;
    public final ly9 d;

    public fy9(ly9 ly9Var, Context context) {
        super(context);
        this.d = ly9Var;
        this.a = new b73((byte) 13);
        m93 m93Var = m93.h;
        this.b = new io(300L, this, m93Var);
        this.c = new io(300L, this, m93Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(canScrollHorizontally(-1));
        float e2 = this.c.e(canScrollHorizontally(1));
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i <= 0 && e2 <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
        }
        super.dispatchDraw(canvas2);
        if (i <= 0 && e2 <= 0.0f) {
            return;
        }
        canvas2.save();
        b73 b73Var = this.a;
        if (i > 0) {
            RectF rectF = cn.P;
            rectF.set(getScrollX(), 0.0f, cn.M(48.0f) + getScrollX(), getHeight());
            b73Var.l(canvas2, rectF, 0, e);
        }
        if (e2 > 0.0f) {
            RectF rectF2 = cn.P;
            rectF2.set((getWidth() + getScrollX()) - cn.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
            b73Var.l(canvas2, rectF2, 2, e2);
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == 1073741824) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), i2);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.d.o0;
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, View.MeasureSpec.getSize(i));
        }
        setMeasuredDimension(Math.min(measuredWidth, i3), getMeasuredHeight());
    }
}
