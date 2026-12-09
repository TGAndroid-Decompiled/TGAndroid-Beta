package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;
public final class no9 extends HorizontalScrollView {
    public final xo3 a;
    public final gn b;
    public final gn c;
    public final so9 d;

    public no9(so9 so9Var, Context context) {
        super(context);
        this.d = so9Var;
        this.a = new xo3((byte) 8);
        t63 t63Var = t63.h;
        this.b = new gn(300L, this, t63Var);
        this.c = new gn(300L, this, t63Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(canScrollHorizontally(-1));
        float d2 = this.c.d(canScrollHorizontally(1));
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i <= 0 && d2 <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
        }
        super.dispatchDraw(canvas2);
        if (i <= 0 && d2 <= 0.0f) {
            return;
        }
        canvas2.save();
        xo3 xo3Var = this.a;
        if (i > 0) {
            RectF rectF = bm.P;
            rectF.set(getScrollX(), 0.0f, bm.M(48.0f) + getScrollX(), getHeight());
            xo3Var.r(canvas2, rectF, 0, d);
        }
        if (d2 > 0.0f) {
            RectF rectF2 = bm.P;
            rectF2.set((getWidth() + getScrollX()) - bm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
            xo3Var.r(canvas2, rectF2, 2, d2);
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
        int i3 = this.d.l0;
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, View.MeasureSpec.getSize(i));
        }
        setMeasuredDimension(Math.min(measuredWidth, i3), getMeasuredHeight());
    }
}
