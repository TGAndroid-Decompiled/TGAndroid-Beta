package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class s69 extends FrameLayout {
    public final u69 a;

    public s69(u69 u69Var, Context context) {
        super(context);
        this.a = u69Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u69 u69Var = this.a;
        ue3 ue3Var = u69Var.M;
        RectF rectF = u69Var.N;
        RectF rectF2 = u69Var.O;
        f5d f5dVar = u69Var.r;
        if (view == f5dVar && u69Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, f5dVar.getWidth(), f5dVar.getHeight());
            f5dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(f5dVar.getLeft(), f5dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < u69Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, u69Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, ue3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = u69Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                ue3Var.q(canvas, rectF, 1, 1.0f);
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
        u69 u69Var = this.a;
        TextView textView = u69Var.x;
        y19 y19Var = u69Var.w;
        f5d f5dVar = u69Var.r;
        getLocationOnScreen(u69Var.W);
        int i7 = u69Var.I.a;
        int width = getWidth();
        hx5 hx5Var = u69Var.I;
        int h = vu8.h(width - hx5Var.a, hx5Var.c, 2, i7);
        int height = (getHeight() - u69Var.I.d) - bm.M(16.0f);
        if (u69Var.c()) {
            i5 = y19Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        y19Var.layout(h - (y19Var.getMeasuredWidth() / 2), i8, ((y19Var.getMeasuredWidth() + 1) / 2) + h, y19Var.getMeasuredHeight() + i8);
        int M = bm.M(36.0f) + Math.max(u69Var.I.b, bm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        u69Var.d();
        int M2 = bm.M(24.0f) + Math.max(u69Var.I.b, bm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - bm.M(24.0f)) - f5dVar.getMeasuredHeight()), (getHeight() - f5dVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (f5dVar.getMeasuredWidth() / 2);
        f5dVar.layout(measuredWidth, max, f5dVar.getMeasuredWidth() + measuredWidth, f5dVar.getMeasuredHeight() + max);
        u69Var.s.layout(0, 0, getWidth(), getHeight());
        u69Var.n.layout(0, 0, getWidth(), getHeight());
        dm0.d(u69Var.F, this);
        u69Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        u69 u69Var = this.a;
        f5d f5dVar = u69Var.r;
        hx5 hx5Var = u69Var.I;
        int max = Math.max(1, (size - hx5Var.a) - hx5Var.c);
        u69Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
        TextView textView = u69Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = (size2 - Math.max(u69Var.I.b, bm.m)) - u69Var.I.d;
        if (u69Var.c()) {
            f = 120.0f;
        }
        int M = max2 - bm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        f5dVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (f5dVar.getMeasuredHeight() > max3) {
            int paddingRight = f5dVar.getPaddingRight() + f5dVar.getPaddingLeft();
            int paddingBottom = f5dVar.getPaddingBottom() + f5dVar.getPaddingTop();
            f5dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, f5dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        u69Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        u69Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
