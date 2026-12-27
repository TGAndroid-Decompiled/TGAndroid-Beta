package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class kia extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final krd e;
    public final Integer f;
    public final pja h;

    public kia(pja pjaVar, Context context, boolean z, boolean z2, krd krdVar, Integer num) {
        super(context);
        this.h = pjaVar;
        this.c = z;
        this.d = z2;
        this.e = krdVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        pja pjaVar = this.h;
        if (!pjaVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                ord.m(paint);
            }
            paint.setColor(ord.u0(ord.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + an.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (pjaVar.l()) {
                rectF = an.P;
                rectF.set((M - (pjaVar.e1 * M)) + getPaddingLeft(), kl4.z(1.0f, pjaVar.f1, height, getPaddingTop()), ((width - M) * pjaVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = an.P;
                rectF.set((M - (pjaVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * pjaVar.e1) + getPaddingLeft() + M, (height * pjaVar.f1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
