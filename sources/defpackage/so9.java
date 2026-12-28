package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;
public final class so9 extends HorizontalScrollView {
    public final bl2 a;
    public final sn b;
    public final sn c;
    public final xo9 d;

    public so9(xo9 xo9Var, Context context) {
        super(context);
        this.d = xo9Var;
        this.a = new bl2((byte) 17);
        h63 h63Var = h63.h;
        this.b = new sn(300L, this, h63Var);
        this.c = new sn(300L, this, h63Var);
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
        bl2 bl2Var = this.a;
        if (i > 0) {
            RectF rectF = nm.P;
            rectF.set(getScrollX(), 0.0f, nm.M(48.0f) + getScrollX(), getHeight());
            bl2Var.l(canvas2, rectF, 0, e);
        }
        if (e2 > 0.0f) {
            RectF rectF2 = nm.P;
            rectF2.set((getWidth() + getScrollX()) - nm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
            bl2Var.l(canvas2, rectF2, 2, e2);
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
