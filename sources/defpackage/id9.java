package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class id9 extends FrameLayout {
    public final kd9 a;

    public id9(kd9 kd9Var, Context context) {
        super(context);
        this.a = kd9Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kd9 kd9Var = this.a;
        b73 b73Var = kd9Var.P;
        RectF rectF = kd9Var.Q;
        RectF rectF2 = kd9Var.R;
        ved vedVar = kd9Var.r;
        if (view == vedVar && kd9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, vedVar.getWidth(), vedVar.getHeight());
            vedVar.getMatrix().mapRect(rectF2);
            rectF2.offset(vedVar.getLeft(), vedVar.getTop());
            rectF2.inset(-cn.M(4.0f), -cn.M(4.0f));
            float M = cn.M(28.0f);
            if (rectF2.top < kd9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, kd9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, b73Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = kd9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                b73Var.l(canvas, rectF, 1, 1.0f);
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
        kd9 kd9Var = this.a;
        TextView textView = kd9Var.x;
        p89 p89Var = kd9Var.w;
        ved vedVar = kd9Var.r;
        getLocationOnScreen(kd9Var.Z);
        int i7 = kd9Var.L.a;
        int width = getWidth();
        b36 b36Var = kd9Var.L;
        int h = j19.h(width - b36Var.a, b36Var.c, 2, i7);
        int height = (getHeight() - kd9Var.L.d) - cn.M(16.0f);
        if (kd9Var.c()) {
            i5 = p89Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        p89Var.layout(h - (p89Var.getMeasuredWidth() / 2), i8, ((p89Var.getMeasuredWidth() + 1) / 2) + h, p89Var.getMeasuredHeight() + i8);
        int M = cn.M(36.0f) + Math.max(kd9Var.L.b, cn.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        kd9Var.d();
        int M2 = cn.M(24.0f) + Math.max(kd9Var.L.b, cn.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + cn.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - cn.M(24.0f)) - vedVar.getMeasuredHeight()), (getHeight() - vedVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (vedVar.getMeasuredWidth() / 2);
        vedVar.layout(measuredWidth, max, vedVar.getMeasuredWidth() + measuredWidth, vedVar.getMeasuredHeight() + max);
        kd9Var.s.layout(0, 0, getWidth(), getHeight());
        kd9Var.n.layout(0, 0, getWidth(), getHeight());
        vn0.d(kd9Var.I, this);
        kd9Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        kd9 kd9Var = this.a;
        ved vedVar = kd9Var.r;
        b36 b36Var = kd9Var.L;
        int max = Math.max(1, (size - b36Var.a) - b36Var.c);
        kd9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), 1073741824));
        TextView textView = kd9Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - cn.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(cn.M(420.0f), Math.max(1, max - cn.M(24.0f)));
        int max2 = (size2 - Math.max(kd9Var.L.b, cn.m)) - kd9Var.L.d;
        if (kd9Var.c()) {
            f = 120.0f;
        }
        int M = max2 - cn.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + cn.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        vedVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (vedVar.getMeasuredHeight() > max3) {
            int paddingRight = vedVar.getPaddingRight() + vedVar.getPaddingLeft();
            int paddingBottom = vedVar.getPaddingBottom() + vedVar.getPaddingTop();
            vedVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, vedVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        kd9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        kd9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
