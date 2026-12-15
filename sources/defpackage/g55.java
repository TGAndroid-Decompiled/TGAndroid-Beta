package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
public final class g55 implements j55 {
    public final Paint a = new Paint(1);
    public int b;

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.drawRect(f, f2, f3, f4, this.a);
    }

    public final void a(int i) {
        if (this.b != i) {
            this.b = i;
            this.a.setColor(i);
        }
    }

    @Override
    public final void t(Paint paint, float f, float f2, float f3, float f4, float f5) {
        paint.setShader(null);
        paint.setColor(this.b);
        paint.setAlpha(go4.d(f5, Color.alpha(this.b)));
    }
}
