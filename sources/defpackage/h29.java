package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h29 extends FrameLayout {
    public final j29 a;

    public h29(j29 j29Var, Context context) {
        super(context);
        this.a = j29Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j29 j29Var = this.a;
        oo3 oo3Var = j29Var.M;
        RectF rectF = j29Var.N;
        RectF rectF2 = j29Var.O;
        czc czcVar = j29Var.r;
        if (view == czcVar && j29Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, czcVar.getWidth(), czcVar.getHeight());
            czcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(czcVar.getLeft(), czcVar.getTop());
            rectF2.inset(-pl.M(4.0f), -pl.M(4.0f));
            float M = pl.M(28.0f);
            if (rectF2.top < j29Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, j29Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, oo3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = j29Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                oo3Var.r(canvas, rectF, 1, 1.0f);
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
        j29 j29Var = this.a;
        TextView textView = j29Var.x;
        yx8 yx8Var = j29Var.w;
        czc czcVar = j29Var.r;
        getLocationOnScreen(j29Var.W);
        int i7 = j29Var.I.a;
        int width = getWidth();
        nu5 nu5Var = j29Var.I;
        int g = xq8.g(width - nu5Var.a, nu5Var.c, 2, i7);
        int height = (getHeight() - j29Var.I.d) - pl.M(16.0f);
        if (j29Var.c()) {
            i5 = yx8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        yx8Var.layout(g - (yx8Var.getMeasuredWidth() / 2), i8, ((yx8Var.getMeasuredWidth() + 1) / 2) + g, yx8Var.getMeasuredHeight() + i8);
        int M = pl.M(36.0f) + Math.max(j29Var.I.b, pl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        j29Var.d();
        int M2 = pl.M(24.0f) + Math.max(j29Var.I.b, pl.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + pl.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - pl.M(24.0f)) - czcVar.getMeasuredHeight()), (getHeight() - czcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (czcVar.getMeasuredWidth() / 2);
        czcVar.layout(measuredWidth, max, czcVar.getMeasuredWidth() + measuredWidth, czcVar.getMeasuredHeight() + max);
        j29Var.s.layout(0, 0, getWidth(), getHeight());
        j29Var.n.layout(0, 0, getWidth(), getHeight());
        sl0.d(j29Var.F, this);
        j29Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        j29 j29Var = this.a;
        czc czcVar = j29Var.r;
        nu5 nu5Var = j29Var.I;
        int max = Math.max(1, (size - nu5Var.a) - nu5Var.c);
        j29Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pl.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), 1073741824));
        TextView textView = j29Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - pl.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(pl.M(420.0f), Math.max(1, max - pl.M(24.0f)));
        int max2 = (size2 - Math.max(j29Var.I.b, pl.m)) - j29Var.I.d;
        if (j29Var.c()) {
            f = 120.0f;
        }
        int M = max2 - pl.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + pl.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        czcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (czcVar.getMeasuredHeight() > max3) {
            int paddingRight = czcVar.getPaddingRight() + czcVar.getPaddingLeft();
            int paddingBottom = czcVar.getPaddingBottom() + czcVar.getPaddingTop();
            czcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, czcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        j29Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        j29Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
