package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class a19 extends FrameLayout {
    public final c19 a;

    public a19(c19 c19Var, Context context) {
        super(context);
        this.a = c19Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c19 c19Var = this.a;
        no3 no3Var = c19Var.M;
        RectF rectF = c19Var.N;
        RectF rectF2 = c19Var.O;
        lxc lxcVar = c19Var.r;
        if (view == lxcVar && c19Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, lxcVar.getWidth(), lxcVar.getHeight());
            lxcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(lxcVar.getLeft(), lxcVar.getTop());
            rectF2.inset(-ol.M(4.0f), -ol.M(4.0f));
            float M = ol.M(28.0f);
            if (rectF2.top < c19Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, c19Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, no3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = c19Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                no3Var.r(canvas, rectF, 1, 1.0f);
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
        c19 c19Var = this.a;
        TextView textView = c19Var.x;
        sw8 sw8Var = c19Var.w;
        lxc lxcVar = c19Var.r;
        getLocationOnScreen(c19Var.W);
        int i7 = c19Var.I.a;
        int width = getWidth();
        fu5 fu5Var = c19Var.I;
        int g = op8.g(width - fu5Var.a, fu5Var.c, 2, i7);
        int height = (getHeight() - c19Var.I.d) - ol.M(16.0f);
        if (c19Var.c()) {
            i5 = sw8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        sw8Var.layout(g - (sw8Var.getMeasuredWidth() / 2), i8, ((sw8Var.getMeasuredWidth() + 1) / 2) + g, sw8Var.getMeasuredHeight() + i8);
        int M = ol.M(36.0f) + Math.max(c19Var.I.b, ol.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        c19Var.d();
        int M2 = ol.M(24.0f) + Math.max(c19Var.I.b, ol.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + ol.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - ol.M(24.0f)) - lxcVar.getMeasuredHeight()), (getHeight() - lxcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (lxcVar.getMeasuredWidth() / 2);
        lxcVar.layout(measuredWidth, max, lxcVar.getMeasuredWidth() + measuredWidth, lxcVar.getMeasuredHeight() + max);
        c19Var.s.layout(0, 0, getWidth(), getHeight());
        c19Var.n.layout(0, 0, getWidth(), getHeight());
        rl0.d(c19Var.F, this);
        c19Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        c19 c19Var = this.a;
        lxc lxcVar = c19Var.r;
        fu5 fu5Var = c19Var.I;
        int max = Math.max(1, (size - fu5Var.a) - fu5Var.c);
        c19Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), 1073741824));
        TextView textView = c19Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(ol.M(420.0f), Math.max(1, max - ol.M(24.0f)));
        int max2 = (size2 - Math.max(c19Var.I.b, ol.m)) - c19Var.I.d;
        if (c19Var.c()) {
            f = 120.0f;
        }
        int M = max2 - ol.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + ol.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        lxcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (lxcVar.getMeasuredHeight() > max3) {
            int paddingRight = lxcVar.getPaddingRight() + lxcVar.getPaddingLeft();
            int paddingBottom = lxcVar.getPaddingBottom() + lxcVar.getPaddingTop();
            lxcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, lxcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        c19Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        c19Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
