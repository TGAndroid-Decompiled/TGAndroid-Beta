package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class q29 extends FrameLayout {
    public final s29 a;

    public q29(s29 s29Var, Context context) {
        super(context);
        this.a = s29Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s29 s29Var = this.a;
        uo3 uo3Var = s29Var.M;
        RectF rectF = s29Var.N;
        RectF rectF2 = s29Var.O;
        jzc jzcVar = s29Var.r;
        if (view == jzcVar && s29Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, jzcVar.getWidth(), jzcVar.getHeight());
            jzcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(jzcVar.getLeft(), jzcVar.getTop());
            rectF2.inset(-ul.M(4.0f), -ul.M(4.0f));
            float M = ul.M(28.0f);
            if (rectF2.top < s29Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, s29Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, uo3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = s29Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                uo3Var.r(canvas, rectF, 1, 1.0f);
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
        s29 s29Var = this.a;
        TextView textView = s29Var.x;
        gy8 gy8Var = s29Var.w;
        jzc jzcVar = s29Var.r;
        getLocationOnScreen(s29Var.W);
        int i7 = s29Var.I.a;
        int width = getWidth();
        uu5 uu5Var = s29Var.I;
        int g = er8.g(width - uu5Var.a, uu5Var.c, 2, i7);
        int height = (getHeight() - s29Var.I.d) - ul.M(16.0f);
        if (s29Var.c()) {
            i5 = gy8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        gy8Var.layout(g - (gy8Var.getMeasuredWidth() / 2), i8, ((gy8Var.getMeasuredWidth() + 1) / 2) + g, gy8Var.getMeasuredHeight() + i8);
        int M = ul.M(36.0f) + Math.max(s29Var.I.b, ul.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        s29Var.d();
        int M2 = ul.M(24.0f) + Math.max(s29Var.I.b, ul.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + ul.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - ul.M(24.0f)) - jzcVar.getMeasuredHeight()), (getHeight() - jzcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (jzcVar.getMeasuredWidth() / 2);
        jzcVar.layout(measuredWidth, max, jzcVar.getMeasuredWidth() + measuredWidth, jzcVar.getMeasuredHeight() + max);
        s29Var.s.layout(0, 0, getWidth(), getHeight());
        s29Var.n.layout(0, 0, getWidth(), getHeight());
        yl0.d(s29Var.F, this);
        s29Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        s29 s29Var = this.a;
        jzc jzcVar = s29Var.r;
        uu5 uu5Var = s29Var.I;
        int max = Math.max(1, (size - uu5Var.a) - uu5Var.c);
        s29Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ul.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), 1073741824));
        TextView textView = s29Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ul.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(ul.M(420.0f), Math.max(1, max - ul.M(24.0f)));
        int max2 = (size2 - Math.max(s29Var.I.b, ul.m)) - s29Var.I.d;
        if (s29Var.c()) {
            f = 120.0f;
        }
        int M = max2 - ul.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + ul.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        jzcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (jzcVar.getMeasuredHeight() > max3) {
            int paddingRight = jzcVar.getPaddingRight() + jzcVar.getPaddingLeft();
            int paddingBottom = jzcVar.getPaddingBottom() + jzcVar.getPaddingTop();
            jzcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, jzcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        s29Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        s29Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
