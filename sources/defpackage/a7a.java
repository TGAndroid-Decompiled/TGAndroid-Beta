package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class a7a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final hvb e;
    public final Integer f;
    public final g8a h;

    public a7a(g8a g8aVar, Context context, boolean z, boolean z2, hvb hvbVar, Integer num) {
        super(context);
        this.h = g8aVar;
        this.c = z;
        this.d = z2;
        this.e = hvbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        g8a g8aVar = this.h;
        if (!g8aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                lvb.m(paint);
            }
            paint.setColor(lvb.v0(lvb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + pl.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (g8aVar.m()) {
                rectF = pl.P;
                rectF.set((M - (g8aVar.b1 * M)) + getPaddingLeft(), tg4.A(1.0f, g8aVar.c1, height, getPaddingTop()), ((width - M) * g8aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = pl.P;
                rectF.set((M - (g8aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * g8aVar.b1) + getPaddingLeft() + M, (height * g8aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
