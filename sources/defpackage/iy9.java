package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class iy9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final io b = new io(new hy9(this, (byte) 0), 420, m93.h, 0);
    public int d = 255;

    public iy9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override
    public final void draw(Canvas canvas) {
        float e = this.b.e(this.c);
        if (e <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * e));
        paint.setShadowLayer(cn.M(12.0f) * e, 0.0f, cn.M(3.0f), l8c.q1(e, 805306368));
        Rect bounds = getBounds();
        float M = cn.M(8.0f) * e;
        float M2 = cn.M(0.0f) * e;
        float M3 = cn.M(12.0f) * e;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (cn.M(6.0f) * e) + (bounds.bottom - M2), M3, M3, paint);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
