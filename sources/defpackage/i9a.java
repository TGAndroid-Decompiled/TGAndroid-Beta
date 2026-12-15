package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class i9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final cyb e;
    public final Integer f;
    public final paa h;

    public i9a(paa paaVar, Context context, boolean z, boolean z2, cyb cybVar, Integer num) {
        super(context);
        this.h = paaVar;
        this.c = z;
        this.d = z2;
        this.e = cybVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        paa paaVar = this.h;
        if (!paaVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                gyb.m(paint);
            }
            paint.setColor(gyb.u0(gyb.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + bm.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (paaVar.m()) {
                rectF = bm.P;
                rectF.set((M - (paaVar.b1 * M)) + getPaddingLeft(), jo4.z(1.0f, paaVar.c1, height, getPaddingTop()), ((width - M) * paaVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = bm.P;
                rectF.set((M - (paaVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * paaVar.b1) + getPaddingLeft() + M, (height * paaVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
