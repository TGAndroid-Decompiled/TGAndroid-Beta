package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class g9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final ayb e;
    public final Integer f;
    public final naa h;

    public g9a(naa naaVar, Context context, boolean z, boolean z2, ayb aybVar, Integer num) {
        super(context);
        this.h = naaVar;
        this.c = z;
        this.d = z2;
        this.e = aybVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        naa naaVar = this.h;
        if (!naaVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                eyb.m(paint);
            }
            paint.setColor(eyb.u0(eyb.A8, this.e));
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
            if (naaVar.m()) {
                rectF = bm.P;
                rectF.set((M - (naaVar.b1 * M)) + getPaddingLeft(), jo4.z(1.0f, naaVar.c1, height, getPaddingTop()), ((width - M) * naaVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = bm.P;
                rectF.set((M - (naaVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * naaVar.b1) + getPaddingLeft() + M, (height * naaVar.c1) + getPaddingTop());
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
