package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class cha extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final f6c e;
    public final Integer f;
    public final iia h;

    public cha(iia iiaVar, Context context, boolean z, boolean z2, f6c f6cVar, Integer num) {
        super(context);
        this.h = iiaVar;
        this.c = z;
        this.d = z2;
        this.e = f6cVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        iia iiaVar = this.h;
        if (!iiaVar.U0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                j6c.m(paint);
            }
            paint.setColor(j6c.u0(j6c.A8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + cm.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (iiaVar.l()) {
                rectF = cm.P;
                rectF.set((M - (iiaVar.e1 * M)) + getPaddingLeft(), nk4.z(1.0f, iiaVar.f1, height, getPaddingTop()), ((width - M) * iiaVar.e1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = cm.P;
                rectF.set((M - (iiaVar.e1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * iiaVar.e1) + getPaddingLeft() + M, (height * iiaVar.f1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
