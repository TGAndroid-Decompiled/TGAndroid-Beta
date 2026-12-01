package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i09 extends FrameLayout {
    public final k09 a;

    public i09(k09 k09Var, Context context) {
        super(context);
        this.a = k09Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k09 k09Var = this.a;
        vn3 vn3Var = k09Var.M;
        RectF rectF = k09Var.N;
        RectF rectF2 = k09Var.O;
        owc owcVar = k09Var.r;
        if (view == owcVar && k09Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, owcVar.getWidth(), owcVar.getHeight());
            owcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(owcVar.getLeft(), owcVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < k09Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, k09Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, vn3Var.x(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = k09Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                vn3Var.s(canvas, rectF, 1, 1.0f);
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
        k09 k09Var = this.a;
        TextView textView = k09Var.x;
        aw8 aw8Var = k09Var.w;
        owc owcVar = k09Var.r;
        getLocationOnScreen(k09Var.W);
        int i7 = k09Var.I.a;
        int width = getWidth();
        lt5 lt5Var = k09Var.I;
        int g = yo8.g(width - lt5Var.a, lt5Var.c, 2, i7);
        int height = (getHeight() - k09Var.I.d) - gl.M(16.0f);
        if (k09Var.c()) {
            i5 = aw8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        aw8Var.layout(g - (aw8Var.getMeasuredWidth() / 2), i8, ((aw8Var.getMeasuredWidth() + 1) / 2) + g, aw8Var.getMeasuredHeight() + i8);
        int M = gl.M(36.0f) + Math.max(k09Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        k09Var.d();
        int M2 = gl.M(24.0f) + Math.max(k09Var.I.b, gl.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - gl.M(24.0f)) - owcVar.getMeasuredHeight()), (getHeight() - owcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (owcVar.getMeasuredWidth() / 2);
        owcVar.layout(measuredWidth, max, owcVar.getMeasuredWidth() + measuredWidth, owcVar.getMeasuredHeight() + max);
        k09Var.s.layout(0, 0, getWidth(), getHeight());
        k09Var.n.layout(0, 0, getWidth(), getHeight());
        fl0.d(k09Var.F, this);
        k09Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        k09 k09Var = this.a;
        owc owcVar = k09Var.r;
        lt5 lt5Var = k09Var.I;
        int max = Math.max(1, (size - lt5Var.a) - lt5Var.c);
        k09Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), 1073741824));
        TextView textView = k09Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = (size2 - Math.max(k09Var.I.b, gl.m)) - k09Var.I.d;
        if (k09Var.c()) {
            f = 120.0f;
        }
        int M = max2 - gl.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        owcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (owcVar.getMeasuredHeight() > max3) {
            int paddingRight = owcVar.getPaddingRight() + owcVar.getPaddingLeft();
            int paddingBottom = owcVar.getPaddingBottom() + owcVar.getPaddingTop();
            owcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, owcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        k09Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        k09Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
