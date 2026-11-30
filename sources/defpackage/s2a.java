package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class s2a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final kqb e;
    public final Integer f;
    public final y3a h;

    public s2a(y3a y3aVar, Context context, boolean z, boolean z2, kqb kqbVar, Integer num) {
        super(context);
        this.h = y3aVar;
        this.c = z;
        this.d = z2;
        this.e = kqbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        y3a y3aVar = this.h;
        if (!y3aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                pqb.m(paint);
            }
            paint.setColor(pqb.v0(pqb.G8, this.e));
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
            if (y3aVar.m()) {
                rectF = gl.P;
                rectF.set((M - (y3aVar.b1 * M)) + getPaddingLeft(), me4.A(1.0f, y3aVar.c1, height, getPaddingTop()), ((width - M) * y3aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = gl.P;
                rectF.set((M - (y3aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * y3aVar.b1) + getPaddingLeft() + M, (height * y3aVar.c1) + getPaddingTop());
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
