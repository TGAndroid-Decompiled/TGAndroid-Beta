package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class r5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final rtb e;
    public final Integer f;
    public final x6a h;

    public r5a(x6a x6aVar, Context context, boolean z, boolean z2, rtb rtbVar, Integer num) {
        super(context);
        this.h = x6aVar;
        this.c = z;
        this.d = z2;
        this.e = rtbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        x6a x6aVar = this.h;
        if (!x6aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                wtb.m(paint);
            }
            paint.setColor(wtb.v0(wtb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + ol.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (x6aVar.m()) {
                rectF = ol.P;
                rectF.set((M - (x6aVar.b1 * M)) + getPaddingLeft(), ig4.A(1.0f, x6aVar.c1, height, getPaddingTop()), ((width - M) * x6aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = ol.P;
                rectF.set((M - (x6aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * x6aVar.b1) + getPaddingLeft() + M, (height * x6aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
