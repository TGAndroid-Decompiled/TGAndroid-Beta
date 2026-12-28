package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h49 extends FrameLayout {
    public final j49 a;

    public h49(j49 j49Var, Context context) {
        super(context);
        this.a = j49Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j49 j49Var = this.a;
        bl2 bl2Var = j49Var.P;
        RectF rectF = j49Var.Q;
        RectF rectF2 = j49Var.R;
        oof oofVar = j49Var.r;
        if (view == oofVar && j49Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, oofVar.getWidth(), oofVar.getHeight());
            oofVar.getMatrix().mapRect(rectF2);
            rectF2.offset(oofVar.getLeft(), oofVar.getTop());
            rectF2.inset(-nm.M(4.0f), -nm.M(4.0f));
            float M = nm.M(28.0f);
            if (rectF2.top < j49Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, j49Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, bl2Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = j49Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                bl2Var.l(canvas, rectF, 1, 1.0f);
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
        j49 j49Var = this.a;
        TextView textView = j49Var.x;
        am8 am8Var = j49Var.w;
        oof oofVar = j49Var.r;
        getLocationOnScreen(j49Var.Z);
        int i7 = j49Var.L.a;
        int width = getWidth();
        dx5 dx5Var = j49Var.L;
        int h = vs8.h(width - dx5Var.a, dx5Var.c, 2, i7);
        int height = (getHeight() - j49Var.L.d) - nm.M(16.0f);
        if (j49Var.c()) {
            i5 = am8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        am8Var.layout(h - (am8Var.getMeasuredWidth() / 2), i8, ((am8Var.getMeasuredWidth() + 1) / 2) + h, am8Var.getMeasuredHeight() + i8);
        int M = nm.M(36.0f) + Math.max(j49Var.L.b, nm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        j49Var.d();
        int M2 = nm.M(24.0f) + Math.max(j49Var.L.b, nm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + nm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - nm.M(24.0f)) - oofVar.getMeasuredHeight()), (getHeight() - oofVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (oofVar.getMeasuredWidth() / 2);
        oofVar.layout(measuredWidth, max, oofVar.getMeasuredWidth() + measuredWidth, oofVar.getMeasuredHeight() + max);
        j49Var.s.layout(0, 0, getWidth(), getHeight());
        j49Var.n.layout(0, 0, getWidth(), getHeight());
        vm0.d(j49Var.I, this);
        j49Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        j49 j49Var = this.a;
        oof oofVar = j49Var.r;
        dx5 dx5Var = j49Var.L;
        int max = Math.max(1, (size - dx5Var.a) - dx5Var.c);
        j49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
        TextView textView = j49Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(nm.M(420.0f), Math.max(1, max - nm.M(24.0f)));
        int max2 = (size2 - Math.max(j49Var.L.b, nm.m)) - j49Var.L.d;
        if (j49Var.c()) {
            f = 120.0f;
        }
        int M = max2 - nm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + nm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        oofVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (oofVar.getMeasuredHeight() > max3) {
            int paddingRight = oofVar.getPaddingRight() + oofVar.getPaddingLeft();
            int paddingBottom = oofVar.getPaddingBottom() + oofVar.getPaddingTop();
            oofVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, oofVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        j49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        j49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
