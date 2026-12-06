package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class l7a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final nvb e;
    public final Integer f;
    public final r8a h;

    public l7a(r8a r8aVar, Context context, boolean z, boolean z2, nvb nvbVar, Integer num) {
        super(context);
        this.h = r8aVar;
        this.c = z;
        this.d = z2;
        this.e = nvbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        r8a r8aVar = this.h;
        if (!r8aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                svb.m(paint);
            }
            paint.setColor(svb.w0(svb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + ul.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (r8aVar.m()) {
                rectF = ul.P;
                rectF.set((M - (r8aVar.b1 * M)) + getPaddingLeft(), xg4.A(1.0f, r8aVar.c1, height, getPaddingTop()), ((width - M) * r8aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = ul.P;
                rectF.set((M - (r8aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * r8aVar.b1) + getPaddingLeft() + M, (height * r8aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
