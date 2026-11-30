package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class fz8 extends FrameLayout {
    public final hz8 a;

    public fz8(hz8 hz8Var, Context context) {
        super(context);
        this.a = hz8Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hz8 hz8Var = this.a;
        cn3 cn3Var = hz8Var.M;
        RectF rectF = hz8Var.N;
        RectF rectF2 = hz8Var.O;
        lvc lvcVar = hz8Var.r;
        if (view == lvcVar && hz8Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, lvcVar.getWidth(), lvcVar.getHeight());
            lvcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(lvcVar.getLeft(), lvcVar.getTop());
            rectF2.inset(-hl.M(4.0f), -hl.M(4.0f));
            float M = hl.M(28.0f);
            if (rectF2.top < hz8Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, hz8Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, cn3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = hz8Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                cn3Var.r(canvas, rectF, 1, 1.0f);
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
        hz8 hz8Var = this.a;
        TextView textView = hz8Var.x;
        xu8 xu8Var = hz8Var.w;
        lvc lvcVar = hz8Var.r;
        getLocationOnScreen(hz8Var.W);
        int i7 = hz8Var.I.a;
        int width = getWidth();
        os5 os5Var = hz8Var.I;
        int g = tn8.g(width - os5Var.a, os5Var.c, 2, i7);
        int height = (getHeight() - hz8Var.I.d) - hl.M(16.0f);
        if (hz8Var.c()) {
            i5 = xu8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        xu8Var.layout(g - (xu8Var.getMeasuredWidth() / 2), i8, ((xu8Var.getMeasuredWidth() + 1) / 2) + g, xu8Var.getMeasuredHeight() + i8);
        int M = hl.M(36.0f) + Math.max(hz8Var.I.b, hl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        hz8Var.d();
        int M2 = hl.M(24.0f) + Math.max(hz8Var.I.b, hl.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + hl.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - hl.M(24.0f)) - lvcVar.getMeasuredHeight()), (getHeight() - lvcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (lvcVar.getMeasuredWidth() / 2);
        lvcVar.layout(measuredWidth, max, lvcVar.getMeasuredWidth() + measuredWidth, lvcVar.getMeasuredHeight() + max);
        hz8Var.s.layout(0, 0, getWidth(), getHeight());
        hz8Var.n.layout(0, 0, getWidth(), getHeight());
        uk0.c(hz8Var.F, this);
        hz8Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        hz8 hz8Var = this.a;
        lvc lvcVar = hz8Var.r;
        os5 os5Var = hz8Var.I;
        int max = Math.max(1, (size - os5Var.a) - os5Var.c);
        hz8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hl.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), 1073741824));
        TextView textView = hz8Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - hl.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(hl.M(420.0f), Math.max(1, max - hl.M(24.0f)));
        int max2 = (size2 - Math.max(hz8Var.I.b, hl.m)) - hz8Var.I.d;
        if (hz8Var.c()) {
            f = 120.0f;
        }
        int M = max2 - hl.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + hl.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        lvcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (lvcVar.getMeasuredHeight() > max3) {
            int paddingRight = lvcVar.getPaddingRight() + lvcVar.getPaddingLeft();
            int paddingBottom = lvcVar.getPaddingBottom() + lvcVar.getPaddingTop();
            lvcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, lvcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        hz8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        hz8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
