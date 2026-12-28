package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class q8a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final wie e;
    public final Integer f;
    public final v9a h;

    public q8a(v9a v9aVar, Context context, boolean z, boolean z2, wie wieVar, Integer num) {
        super(context);
        this.h = v9aVar;
        this.c = z;
        this.d = z2;
        this.e = wieVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        v9a v9aVar = this.h;
        if (!v9aVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                aje.m(paint);
            }
            paint.setColor(aje.u0(aje.A8, this.e));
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
            if (v9aVar.l()) {
                rectF = nm.P;
                rectF.set((M - (v9aVar.e1 * M)) + getPaddingLeft(), rh4.z(1.0f, v9aVar.f1, height, getPaddingTop()), ((width - M) * v9aVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = nm.P;
                rectF.set((M - (v9aVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * v9aVar.e1) + getPaddingLeft() + M, (height * v9aVar.f1) + getPaddingTop());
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
