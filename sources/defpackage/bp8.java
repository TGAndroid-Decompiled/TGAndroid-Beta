package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class bp8 extends lr {
    public d0b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = gl.M(10.0f);
        d0b d0bVar = this.e;
        d0bVar.c.set(gl.M(5.0f), gl.M(5.0f), getMeasuredWidth() - gl.M(5.0f), getMeasuredHeight() - gl.M(5.0f));
        float f = -M;
        d0bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        d0bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), this.f);
        super.draw(canvas);
    }
}
