package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class b49 extends FrameLayout {
    public final d49 a;

    public b49(d49 d49Var, Context context) {
        super(context);
        this.a = d49Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d49 d49Var = this.a;
        xo3 xo3Var = d49Var.M;
        RectF rectF = d49Var.N;
        RectF rectF2 = d49Var.O;
        b0d b0dVar = d49Var.r;
        if (view == b0dVar && d49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, b0dVar.getWidth(), b0dVar.getHeight());
            b0dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(b0dVar.getLeft(), b0dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < d49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, d49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, xo3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = d49Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                xo3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        d49 d49Var = this.a;
        TextView textView = d49Var.x;
        mz8 mz8Var = d49Var.w;
        b0d b0dVar = d49Var.r;
        getLocationOnScreen(d49Var.W);
        int i7 = d49Var.I.a;
        int width = getWidth();
        yv5 yv5Var = d49Var.I;
        int g = js8.g(width - yv5Var.a, yv5Var.c, 2, i7);
        int height = (getHeight() - d49Var.I.d) - bm.M(16.0f);
        if (d49Var.c()) {
            i5 = mz8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        mz8Var.layout(g - (mz8Var.getMeasuredWidth() / 2), i8, ((mz8Var.getMeasuredWidth() + 1) / 2) + g, mz8Var.getMeasuredHeight() + i8);
        int M = bm.M(36.0f) + Math.max(d49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        d49Var.d();
        int M2 = bm.M(24.0f) + Math.max(d49Var.I.b, bm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - bm.M(24.0f)) - b0dVar.getMeasuredHeight()), (getHeight() - b0dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (b0dVar.getMeasuredWidth() / 2);
        b0dVar.layout(measuredWidth, max, b0dVar.getMeasuredWidth() + measuredWidth, b0dVar.getMeasuredHeight() + max);
        d49Var.s.layout(0, 0, getWidth(), getHeight());
        d49Var.n.layout(0, 0, getWidth(), getHeight());
        dm0.d(d49Var.F, this);
        d49Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        d49 d49Var = this.a;
        b0d b0dVar = d49Var.r;
        yv5 yv5Var = d49Var.I;
        int max = Math.max(1, (size - yv5Var.a) - yv5Var.c);
        d49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
        TextView textView = d49Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = (size2 - Math.max(d49Var.I.b, bm.m)) - d49Var.I.d;
        if (d49Var.c()) {
            f = 120.0f;
        }
        int M = max2 - bm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        b0dVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (b0dVar.getMeasuredHeight() > max3) {
            int paddingRight = b0dVar.getPaddingRight() + b0dVar.getPaddingLeft();
            int paddingBottom = b0dVar.getPaddingBottom() + b0dVar.getPaddingTop();
            b0dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, b0dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        d49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        d49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
