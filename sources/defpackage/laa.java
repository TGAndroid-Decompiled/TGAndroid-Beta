package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class laa extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final ule e;
    public final Integer f;
    public final qba h;

    public laa(qba qbaVar, Context context, boolean z, boolean z2, ule uleVar, Integer num) {
        super(context);
        this.h = qbaVar;
        this.c = z;
        this.d = z2;
        this.e = uleVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        qba qbaVar = this.h;
        if (!qbaVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                yle.m(paint);
            }
            paint.setColor(yle.u0(yle.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + nm.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (qbaVar.l()) {
                rectF = nm.P;
                rectF.set((M - (qbaVar.e1 * M)) + getPaddingLeft(), sh4.z(1.0f, qbaVar.f1, height, getPaddingTop()), ((width - M) * qbaVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = nm.P;
                rectF.set((M - (qbaVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * qbaVar.e1) + getPaddingLeft() + M, (height * qbaVar.f1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
