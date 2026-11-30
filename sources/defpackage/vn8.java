package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class vn8 extends mr {
    public yya e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = hl.M(10.0f);
        yya yyaVar = this.e;
        yyaVar.c.set(hl.M(5.0f), hl.M(5.0f), getMeasuredWidth() - hl.M(5.0f), getMeasuredHeight() - hl.M(5.0f));
        float f = -M;
        yyaVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        yyaVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), this.f);
        super.draw(canvas);
    }
}
