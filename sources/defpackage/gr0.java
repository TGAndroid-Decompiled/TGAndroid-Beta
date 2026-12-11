package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class gr0 extends Drawable {
    public final long a;
    public final Drawable b;
    public final Paint c;
    private final Path d;
    public boolean e;
    public final fn f;

    public gr0(Context context) {
        Paint paint = new Paint(1);
        this.c = paint;
        Path path = new Path();
        this.d = path;
        this.e = false;
        this.f = new fn(new tz(this, (byte) 25), 420L, r63.h, 0);
        this.a = System.currentTimeMillis();
        this.b = j10.e(context, 2131231250);
        paint.setPathEffect(new CornerPathEffect(am.M(1.0f)));
        path.rewind();
        path.moveTo(-am.O(1.33f), am.O(0.16f));
        path.lineTo(-am.O(1.33f), -am.O(3.5f));
        path.lineTo(am.O(1.33f), -am.O(3.5f));
        path.lineTo(am.O(1.33f), am.O(0.16f));
        path.lineTo(am.O(3.5f), am.O(0.16f));
        path.lineTo(0.0f, am.O(3.5f));
        path.lineTo(-am.O(3.5f), am.O(0.16f));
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
            canvas.translate(-am.O(8.166f), am.O(5.0f));
            float f = (d * 0.5f) + 0.5f;
            canvas.scale(f, f);
            int r1 = jwb.r1(0.4f, -1);
            Paint paint = this.c;
            paint.setColor(r1);
            canvas.drawPath(this.d, paint);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.a) % 450)) / 450.0f;
            float f2 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-am.M(5.0f), am.U1(-am.O(3.5f), am.O(3.5f), currentTimeMillis), am.M(5.0f), am.U1(-am.O(3.5f), am.O(3.5f), f2));
            paint.setColor(jwb.r1(1.0f, -1));
            canvas.drawPath(this.d, paint);
            canvas.restore();
            if (f2 > 1.0f) {
                canvas.save();
                canvas.clipRect(-am.M(5.0f), am.U1(-am.O(3.5f), am.O(3.5f), 0.0f), am.M(5.0f), am.U1(-am.O(3.5f), am.O(3.5f), f2 - 1.0f));
                paint.setColor(jwb.r1(1.0f, -1));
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
