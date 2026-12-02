package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class s5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final stb e;
    public final Integer f;
    public final y6a h;

    public s5a(y6a y6aVar, Context context, boolean z, boolean z2, stb stbVar, Integer num) {
        super(context);
        this.h = y6aVar;
        this.c = z;
        this.d = z2;
        this.e = stbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        y6a y6aVar = this.h;
        if (!y6aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                xtb.m(paint);
            }
            paint.setColor(xtb.v0(xtb.G8, this.e));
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
            if (y6aVar.m()) {
                rectF = ol.P;
                rectF.set((M - (y6aVar.b1 * M)) + getPaddingLeft(), jg4.A(1.0f, y6aVar.c1, height, getPaddingTop()), ((width - M) * y6aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = ol.P;
                rectF.set((M - (y6aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * y6aVar.b1) + getPaddingLeft() + M, (height * y6aVar.c1) + getPaddingTop());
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
