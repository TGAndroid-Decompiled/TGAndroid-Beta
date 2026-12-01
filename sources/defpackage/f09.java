package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class f09 extends FrameLayout {
    public final h09 a;

    public f09(h09 h09Var, Context context) {
        super(context);
        this.a = h09Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h09 h09Var = this.a;
        un3 un3Var = h09Var.M;
        RectF rectF = h09Var.N;
        RectF rectF2 = h09Var.O;
        lwc lwcVar = h09Var.r;
        if (view == lwcVar && h09Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, lwcVar.getWidth(), lwcVar.getHeight());
            lwcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(lwcVar.getLeft(), lwcVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < h09Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, h09Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, un3Var.x(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = h09Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                un3Var.s(canvas, rectF, 1, 1.0f);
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
        h09 h09Var = this.a;
        TextView textView = h09Var.x;
        xv8 xv8Var = h09Var.w;
        lwc lwcVar = h09Var.r;
        getLocationOnScreen(h09Var.W);
        int i7 = h09Var.I.a;
        int width = getWidth();
        kt5 kt5Var = h09Var.I;
        int g = vo8.g(width - kt5Var.a, kt5Var.c, 2, i7);
        int height = (getHeight() - h09Var.I.d) - gl.M(16.0f);
        if (h09Var.c()) {
            i5 = xv8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        xv8Var.layout(g - (xv8Var.getMeasuredWidth() / 2), i8, ((xv8Var.getMeasuredWidth() + 1) / 2) + g, xv8Var.getMeasuredHeight() + i8);
        int M = gl.M(36.0f) + Math.max(h09Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        h09Var.d();
        int M2 = gl.M(24.0f) + Math.max(h09Var.I.b, gl.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - gl.M(24.0f)) - lwcVar.getMeasuredHeight()), (getHeight() - lwcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (lwcVar.getMeasuredWidth() / 2);
        lwcVar.layout(measuredWidth, max, lwcVar.getMeasuredWidth() + measuredWidth, lwcVar.getMeasuredHeight() + max);
        h09Var.s.layout(0, 0, getWidth(), getHeight());
        h09Var.n.layout(0, 0, getWidth(), getHeight());
        fl0.d(h09Var.F, this);
        h09Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        h09 h09Var = this.a;
        lwc lwcVar = h09Var.r;
        kt5 kt5Var = h09Var.I;
        int max = Math.max(1, (size - kt5Var.a) - kt5Var.c);
        h09Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), 1073741824));
        TextView textView = h09Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = (size2 - Math.max(h09Var.I.b, gl.m)) - h09Var.I.d;
        if (h09Var.c()) {
            f = 120.0f;
        }
        int M = max2 - gl.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        lwcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (lwcVar.getMeasuredHeight() > max3) {
            int paddingRight = lwcVar.getPaddingRight() + lwcVar.getPaddingLeft();
            int paddingBottom = lwcVar.getPaddingBottom() + lwcVar.getPaddingTop();
            lwcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, lwcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        h09Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        h09Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
