package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class b5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final ysb e;
    public final Integer f;
    public final h6a h;

    public b5a(h6a h6aVar, Context context, boolean z, boolean z2, ysb ysbVar, Integer num) {
        super(context);
        this.h = h6aVar;
        this.c = z;
        this.d = z2;
        this.e = ysbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        h6a h6aVar = this.h;
        if (!h6aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                ctb.m(paint);
            }
            paint.setColor(ctb.v0(ctb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + gl.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (h6aVar.m()) {
                rectF = gl.P;
                rectF.set((M - (h6aVar.b1 * M)) + getPaddingLeft(), of4.A(1.0f, h6aVar.c1, height, getPaddingTop()), ((width - M) * h6aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = gl.P;
                rectF.set((M - (h6aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * h6aVar.b1) + getPaddingLeft() + M, (height * h6aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
