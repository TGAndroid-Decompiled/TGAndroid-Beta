package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class fy8 extends FrameLayout {
    public final hy8 a;

    public fy8(hy8 hy8Var, Context context) {
        super(context);
        this.a = hy8Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hy8 hy8Var = this.a;
        wn3 wn3Var = hy8Var.M;
        RectF rectF = hy8Var.N;
        RectF rectF2 = hy8Var.O;
        kuc kucVar = hy8Var.r;
        if (view == kucVar && hy8Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, kucVar.getWidth(), kucVar.getHeight());
            kucVar.getMatrix().mapRect(rectF2);
            rectF2.offset(kucVar.getLeft(), kucVar.getTop());
            rectF2.inset(-hm.L(4.0f), -hm.L(4.0f));
            float L = hm.L(28.0f);
            if (rectF2.top < hy8Var.K + L && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, hy8Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, wn3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = hy8Var.K;
                rectF.set(f, f2, rectF2.right, L + f2);
                wn3Var.r(canvas, rectF, 1, 1.0f);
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
        hy8 hy8Var = this.a;
        TextView textView = hy8Var.x;
        xt8 xt8Var = hy8Var.w;
        kuc kucVar = hy8Var.r;
        getLocationOnScreen(hy8Var.W);
        int i7 = hy8Var.I.a;
        int width = getWidth();
        gs5 gs5Var = hy8Var.I;
        int g = um8.g(width - gs5Var.a, gs5Var.c, 2, i7);
        int height = (getHeight() - hy8Var.I.d) - hm.L(16.0f);
        if (hy8Var.c()) {
            i5 = xt8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        xt8Var.layout(g - (xt8Var.getMeasuredWidth() / 2), i8, ((xt8Var.getMeasuredWidth() + 1) / 2) + g, xt8Var.getMeasuredHeight() + i8);
        int L = hm.L(36.0f) + Math.max(hy8Var.I.b, hm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), L, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + L);
        hy8Var.d();
        int L2 = hm.L(24.0f) + Math.max(hy8Var.I.b, hm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + hm.L(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + L2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - hm.L(24.0f)) - kucVar.getMeasuredHeight()), (getHeight() - kucVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (kucVar.getMeasuredWidth() / 2);
        kucVar.layout(measuredWidth, max, kucVar.getMeasuredWidth() + measuredWidth, kucVar.getMeasuredHeight() + max);
        hy8Var.s.layout(0, 0, getWidth(), getHeight());
        hy8Var.n.layout(0, 0, getWidth(), getHeight());
        ul0.c(hy8Var.F, this);
        hy8Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        hy8 hy8Var = this.a;
        kuc kucVar = hy8Var.r;
        gs5 gs5Var = hy8Var.I;
        int max = Math.max(1, (size - gs5Var.a) - gs5Var.c);
        hy8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hm.L(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), 1073741824));
        TextView textView = hy8Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hm.L(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(hm.L(420.0f), Math.max(1, max - hm.L(24.0f)));
        int max2 = (size2 - Math.max(hy8Var.I.b, hm.m)) - hy8Var.I.d;
        if (hy8Var.c()) {
            f = 120.0f;
        }
        int L = max2 - hm.L(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + hm.L(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, L - i3);
        kucVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (kucVar.getMeasuredHeight() > max3) {
            int paddingRight = kucVar.getPaddingRight() + kucVar.getPaddingLeft();
            int paddingBottom = kucVar.getPaddingBottom() + kucVar.getPaddingTop();
            kucVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, kucVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        hy8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        hy8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
