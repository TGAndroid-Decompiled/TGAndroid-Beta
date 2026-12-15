package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class rp9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final gn b = new gn(new j49(this, (byte) 23), 420, f73.h, 0);
    public int d = 255;

    public rp9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override
    public final void draw(Canvas canvas) {
        float d = this.b.d(this.c);
        if (d <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * d));
        paint.setShadowLayer(bm.M(12.0f) * d, 0.0f, bm.M(3.0f), eyb.p1(d, 805306368));
        Rect bounds = getBounds();
        float M = bm.M(8.0f) * d;
        float M2 = bm.M(0.0f) * d;
        float M3 = bm.M(12.0f) * d;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (bm.M(6.0f) * d) + (bounds.bottom - M2), M3, M3, paint);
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
