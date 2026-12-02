package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class uq0 extends Drawable {
    public final long a;
    public final Drawable b;
    public final Paint c;
    private final Path d;
    public boolean e;
    public final tm f;

    public uq0(Context context) {
        Paint paint = new Paint(1);
        this.c = paint;
        Path path = new Path();
        this.d = path;
        this.e = false;
        this.f = new tm(new e00(this, (byte) 24), 420L, j63.h, 0);
        this.a = System.currentTimeMillis();
        this.b = z00.e(context, 2131231250);
        paint.setPathEffect(new CornerPathEffect(ol.M(1.0f)));
        path.rewind();
        path.moveTo(-ol.O(1.33f), ol.O(0.16f));
        path.lineTo(-ol.O(1.33f), -ol.O(3.5f));
        path.lineTo(ol.O(1.33f), -ol.O(3.5f));
        path.lineTo(ol.O(1.33f), ol.O(0.16f));
        path.lineTo(ol.O(3.5f), ol.O(0.16f));
        path.lineTo(0.0f, ol.O(3.5f));
        path.lineTo(-ol.O(3.5f), ol.O(0.16f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Drawable drawable = this.b;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(getBounds().centerX(), getBounds().centerY());
            canvas.translate(-ol.O(8.166f), ol.O(5.0f));
            float f = (d * 0.5f) + 0.5f;
            canvas.scale(f, f);
            int p1 = xtb.p1(0.4f, -1);
            Paint paint = this.c;
            paint.setColor(p1);
            canvas.drawPath(this.d, paint);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.a) % 450)) / 450.0f;
            float f2 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-ol.M(5.0f), ol.S1(-ol.O(3.5f), ol.O(3.5f), currentTimeMillis), ol.M(5.0f), ol.S1(-ol.O(3.5f), ol.O(3.5f), f2));
            paint.setColor(xtb.p1(1.0f, -1));
            canvas.drawPath(this.d, paint);
            canvas.restore();
            if (f2 > 1.0f) {
                canvas.save();
                canvas.clipRect(-ol.M(5.0f), ol.S1(-ol.O(3.5f), ol.O(3.5f), 0.0f), ol.M(5.0f), ol.S1(-ol.O(3.5f), ol.O(3.5f), f2 - 1.0f));
                paint.setColor(xtb.p1(1.0f, -1));
                canvas.drawPath(this.d, paint);
                canvas.restore();
            }
            canvas.restore();
            invalidateSelf();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.b.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.b.getIntrinsicWidth();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
