package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class qb9 extends FrameLayout {
    public final sb9 a;

    public qb9(sb9 sb9Var, Context context) {
        super(context);
        this.a = sb9Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sb9 sb9Var = this.a;
        re3 re3Var = sb9Var.P;
        RectF rectF = sb9Var.Q;
        RectF rectF2 = sb9Var.R;
        hcd hcdVar = sb9Var.r;
        if (view == hcdVar && sb9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, hcdVar.getWidth(), hcdVar.getHeight());
            hcdVar.getMatrix().mapRect(rectF2);
            rectF2.offset(hcdVar.getLeft(), hcdVar.getTop());
            rectF2.inset(-cm.M(4.0f), -cm.M(4.0f));
            float M = cm.M(28.0f);
            if (rectF2.top < sb9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, sb9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, re3Var.u(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = sb9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                re3Var.n(canvas, rectF, 1, 1.0f);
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
        sb9 sb9Var = this.a;
        TextView textView = sb9Var.x;
        d79 d79Var = sb9Var.w;
        hcd hcdVar = sb9Var.r;
        getLocationOnScreen(sb9Var.Z);
        int i7 = sb9Var.L.a;
        int width = getWidth();
        u16 u16Var = sb9Var.L;
        int g = wz8.g(width - u16Var.a, u16Var.c, 2, i7);
        int height = (getHeight() - sb9Var.L.d) - cm.M(16.0f);
        if (sb9Var.c()) {
            i5 = d79Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        d79Var.layout(g - (d79Var.getMeasuredWidth() / 2), i8, ((d79Var.getMeasuredWidth() + 1) / 2) + g, d79Var.getMeasuredHeight() + i8);
        int M = cm.M(36.0f) + Math.max(sb9Var.L.b, cm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        sb9Var.d();
        int M2 = cm.M(24.0f) + Math.max(sb9Var.L.b, cm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + cm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - cm.M(24.0f)) - hcdVar.getMeasuredHeight()), (getHeight() - hcdVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (hcdVar.getMeasuredWidth() / 2);
        hcdVar.layout(measuredWidth, max, hcdVar.getMeasuredWidth() + measuredWidth, hcdVar.getMeasuredHeight() + max);
        sb9Var.s.layout(0, 0, getWidth(), getHeight());
        sb9Var.n.layout(0, 0, getWidth(), getHeight());
        um0.d(sb9Var.I, this);
        sb9Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        sb9 sb9Var = this.a;
        hcd hcdVar = sb9Var.r;
        u16 u16Var = sb9Var.L;
        int max = Math.max(1, (size - u16Var.a) - u16Var.c);
        sb9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), 1073741824));
        TextView textView = sb9Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(cm.M(420.0f), Math.max(1, max - cm.M(24.0f)));
        int max2 = (size2 - Math.max(sb9Var.L.b, cm.m)) - sb9Var.L.d;
        if (sb9Var.c()) {
            f = 120.0f;
        }
        int M = max2 - cm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + cm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        hcdVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (hcdVar.getMeasuredHeight() > max3) {
            int paddingRight = hcdVar.getPaddingRight() + hcdVar.getPaddingLeft();
            int paddingBottom = hcdVar.getPaddingBottom() + hcdVar.getPaddingTop();
            hcdVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, hcdVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        sb9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        sb9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
