package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ed9 extends FrameLayout {
    public final gd9 a;

    public ed9(gd9 gd9Var, Context context) {
        super(context);
        this.a = gd9Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gd9 gd9Var = this.a;
        t63 t63Var = gd9Var.P;
        RectF rectF = gd9Var.Q;
        RectF rectF2 = gd9Var.R;
        cye cyeVar = gd9Var.r;
        if (view == cyeVar && gd9Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, cyeVar.getWidth(), cyeVar.getHeight());
            cyeVar.getMatrix().mapRect(rectF2);
            rectF2.offset(cyeVar.getLeft(), cyeVar.getTop());
            rectF2.inset(-an.M(4.0f), -an.M(4.0f));
            float M = an.M(28.0f);
            if (rectF2.top < gd9Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, gd9Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, t63Var.s(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = gd9Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                t63Var.l(canvas, rectF, 1, 1.0f);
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
        gd9 gd9Var = this.a;
        TextView textView = gd9Var.x;
        k79 k79Var = gd9Var.w;
        cye cyeVar = gd9Var.r;
        getLocationOnScreen(gd9Var.Z);
        int i7 = gd9Var.L.a;
        int width = getWidth();
        t26 t26Var = gd9Var.L;
        int h = g19.h(width - t26Var.a, t26Var.c, 2, i7);
        int height = (getHeight() - gd9Var.L.d) - an.M(16.0f);
        if (gd9Var.c()) {
            i5 = k79Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        k79Var.layout(h - (k79Var.getMeasuredWidth() / 2), i8, ((k79Var.getMeasuredWidth() + 1) / 2) + h, k79Var.getMeasuredHeight() + i8);
        int M = an.M(36.0f) + Math.max(gd9Var.L.b, an.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        gd9Var.d();
        int M2 = an.M(24.0f) + Math.max(gd9Var.L.b, an.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + an.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - an.M(24.0f)) - cyeVar.getMeasuredHeight()), (getHeight() - cyeVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (cyeVar.getMeasuredWidth() / 2);
        cyeVar.layout(measuredWidth, max, cyeVar.getMeasuredWidth() + measuredWidth, cyeVar.getMeasuredHeight() + max);
        gd9Var.s.layout(0, 0, getWidth(), getHeight());
        gd9Var.n.layout(0, 0, getWidth(), getHeight());
        rn0.d(gd9Var.I, this);
        gd9Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        gd9 gd9Var = this.a;
        cye cyeVar = gd9Var.r;
        t26 t26Var = gd9Var.L;
        int max = Math.max(1, (size - t26Var.a) - t26Var.c);
        gd9Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), 1073741824));
        TextView textView = gd9Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - an.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(an.M(420.0f), Math.max(1, max - an.M(24.0f)));
        int max2 = (size2 - Math.max(gd9Var.L.b, an.m)) - gd9Var.L.d;
        if (gd9Var.c()) {
            f = 120.0f;
        }
        int M = max2 - an.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + an.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        cyeVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (cyeVar.getMeasuredHeight() > max3) {
            int paddingRight = cyeVar.getPaddingRight() + cyeVar.getPaddingLeft();
            int paddingBottom = cyeVar.getPaddingBottom() + cyeVar.getPaddingTop();
            cyeVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, cyeVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        gd9Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        gd9Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
