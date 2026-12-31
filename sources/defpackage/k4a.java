package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class k4a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final wue e;
    public final Integer f;
    public final q5a h;

    public k4a(q5a q5aVar, Context context, boolean z, boolean z2, wue wueVar, Integer num) {
        super(context);
        this.h = q5aVar;
        this.c = z;
        this.d = z2;
        this.e = wueVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        q5a q5aVar = this.h;
        if (!q5aVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                ave.m(paint);
            }
            paint.setColor(ave.u0(ave.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + pm.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (q5aVar.l()) {
                rectF = pm.P;
                rectF.set((M - (q5aVar.e1 * M)) + getPaddingLeft(), of4.A(1.0f, q5aVar.f1, height, getPaddingTop()), ((width - M) * q5aVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = pm.P;
                rectF.set((M - (q5aVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * q5aVar.e1) + getPaddingLeft() + M, (height * q5aVar.f1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
