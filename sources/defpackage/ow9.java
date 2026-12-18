package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;
public final class ow9 extends HorizontalScrollView {
    public final re3 a;
    public final hn b;
    public final hn c;
    public final tw9 d;

    public ow9(tw9 tw9Var, Context context) {
        super(context);
        this.d = tw9Var;
        this.a = new re3((byte) 12);
        i83 i83Var = i83.h;
        this.b = new hn(300L, this, i83Var);
        this.c = new hn(300L, this, i83Var);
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
        re3 re3Var = this.a;
        if (i > 0) {
            RectF rectF = cm.P;
            rectF.set(getScrollX(), 0.0f, cm.M(48.0f) + getScrollX(), getHeight());
            re3Var.n(canvas2, rectF, 0, d);
        }
        if (d2 > 0.0f) {
            RectF rectF2 = cm.P;
            rectF2.set((getWidth() + getScrollX()) - cm.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
            re3Var.n(canvas2, rectF2, 2, d2);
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
