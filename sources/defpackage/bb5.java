package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
public final class bb5 implements eb5 {
    public final Paint a = new Paint(1);
    public int b;

    public final void a(int i) {
        if (this.b != i) {
            this.b = i;
            this.a.setColor(i);
        }
    }

    @Override
    public final void e(Paint paint, float f, float f2, float f3, float f4, float f5) {
        paint.setShader(null);
        paint.setColor(this.b);
        paint.setAlpha(kl4.f(f5, Color.alpha(this.b)));
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
