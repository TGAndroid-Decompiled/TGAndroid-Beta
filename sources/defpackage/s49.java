package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class s49 extends FrameLayout {
    public final u49 a;

    public s49(u49 u49Var, Context context) {
        super(context);
        this.a = u49Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u49 u49Var = this.a;
        jp3 jp3Var = u49Var.M;
        RectF rectF = u49Var.N;
        RectF rectF2 = u49Var.O;
        l1d l1dVar = u49Var.r;
        if (view == l1dVar && u49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, l1dVar.getWidth(), l1dVar.getHeight());
            l1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(l1dVar.getLeft(), l1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < u49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, u49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, jp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = u49Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                jp3Var.q(canvas, rectF, 1, 1.0f);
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
        u49 u49Var = this.a;
        TextView textView = u49Var.x;
        e09 e09Var = u49Var.w;
        l1d l1dVar = u49Var.r;
        getLocationOnScreen(u49Var.W);
        int i7 = u49Var.I.a;
        int width = getWidth();
        sw5 sw5Var = u49Var.I;
        int g = zs8.g(width - sw5Var.a, sw5Var.c, 2, i7);
        int height = (getHeight() - u49Var.I.d) - bm.M(16.0f);
        if (u49Var.c()) {
            i5 = e09Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        e09Var.layout(g - (e09Var.getMeasuredWidth() / 2), i8, ((e09Var.getMeasuredWidth() + 1) / 2) + g, e09Var.getMeasuredHeight() + i8);
        int M = bm.M(36.0f) + Math.max(u49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        u49Var.d();
        int M2 = bm.M(24.0f) + Math.max(u49Var.I.b, bm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - bm.M(24.0f)) - l1dVar.getMeasuredHeight()), (getHeight() - l1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (l1dVar.getMeasuredWidth() / 2);
        l1dVar.layout(measuredWidth, max, l1dVar.getMeasuredWidth() + measuredWidth, l1dVar.getMeasuredHeight() + max);
        u49Var.s.layout(0, 0, getWidth(), getHeight());
        u49Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(u49Var.F, this);
        u49Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        u49 u49Var = this.a;
        l1d l1dVar = u49Var.r;
        sw5 sw5Var = u49Var.I;
        int max = Math.max(1, (size - sw5Var.a) - sw5Var.c);
        u49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
        TextView textView = u49Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = (size2 - Math.max(u49Var.I.b, bm.m)) - u49Var.I.d;
        if (u49Var.c()) {
            f = 120.0f;
        }
        int M = max2 - bm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        l1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (l1dVar.getMeasuredHeight() > max3) {
            int paddingRight = l1dVar.getPaddingRight() + l1dVar.getPaddingLeft();
            int paddingBottom = l1dVar.getPaddingBottom() + l1dVar.getPaddingTop();
            l1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, l1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        u49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        u49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
