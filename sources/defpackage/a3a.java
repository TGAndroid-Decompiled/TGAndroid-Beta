package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class a3a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final wqb e;
    public final Integer f;
    public final g4a h;

    public a3a(g4a g4aVar, Context context, boolean z, boolean z2, wqb wqbVar, Integer num) {
        super(context);
        this.h = g4aVar;
        this.c = z;
        this.d = z2;
        this.e = wqbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        g4a g4aVar = this.h;
        if (!g4aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                brb.m(paint);
            }
            paint.setColor(brb.v0(brb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float L = intValue + hm.L(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (g4aVar.m()) {
                rectF = hm.P;
                rectF.set((L - (g4aVar.b1 * L)) + getPaddingLeft(), te4.A(1.0f, g4aVar.c1, height, getPaddingTop()), ((width - L) * g4aVar.b1) + getPaddingLeft() + L, getPaddingTop() + height);
            } else {
                rectF = hm.P;
                rectF.set((L - (g4aVar.b1 * L)) + getPaddingLeft(), getPaddingTop(), ((width - L) * g4aVar.b1) + getPaddingLeft() + L, (height * g4aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
