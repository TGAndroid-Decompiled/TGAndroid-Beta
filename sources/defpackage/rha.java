package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class rha extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final z6c e;
    public final Integer f;
    public final xia h;

    public rha(xia xiaVar, Context context, boolean z, boolean z2, z6c z6cVar, Integer num) {
        super(context);
        this.h = xiaVar;
        this.c = z;
        this.d = z2;
        this.e = z6cVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        xia xiaVar = this.h;
        if (!xiaVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                d7c.m(paint);
            }
            paint.setColor(d7c.u0(d7c.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + cn.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (xiaVar.l()) {
                rectF = cn.P;
                rectF.set((M - (xiaVar.e1 * M)) + getPaddingLeft(), pl4.z(1.0f, xiaVar.f1, height, getPaddingTop()), ((width - M) * xiaVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = cn.P;
                rectF.set((M - (xiaVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * xiaVar.e1) + getPaddingLeft() + M, (height * xiaVar.f1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
