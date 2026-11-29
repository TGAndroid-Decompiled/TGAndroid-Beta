package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class rj7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final mn f;

    public rj7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new mn(new c97(this, (byte) 4), 320L, r53.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(hm.N(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-hm.N(3.75f), -hm.N(5.4166f));
        path.lineTo(hm.N(3.75f), 0.0f);
        path.lineTo(-hm.N(3.75f), hm.N(5.4166f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float N = hm.N(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(N);
        float N2 = hm.N(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(N2);
        float d = this.f.d(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float N3 = hm.N(10.66f);
        RectF rectF = hm.P;
        rectF.set(centerX - N3, centerY - N3, centerX + N3, N3 + centerY);
        canvas.drawRoundRect(rectF, hm.N(8.33f), hm.N(8.33f), paint);
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(hm.N(1.0f) + centerX, centerY - hm.N(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (i > 0) {
            if (this.e) {
                canvas2 = canvas;
                canvas2.drawLine(centerX - hm.N(8.33f), centerY - hm.N(8.33f), bq1.e(16.66f, d, centerX - hm.N(8.33f)), bq1.e(16.66f, d, centerY - hm.N(8.33f)), paint2);
                canvas2.drawLine(centerX - hm.N(8.33f), centerY - hm.N(8.33f), bq1.e(16.66f, d, centerX - hm.N(8.33f)), bq1.e(16.66f, d, centerY - hm.N(8.33f)), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(hm.N(8.33f) + centerX, hm.N(8.33f) + centerY, (hm.N(8.33f) + centerX) - (hm.N(16.66f) * d), (hm.N(8.33f) + centerY) - (hm.N(16.66f) * d), paint2);
                canvas2.drawLine(hm.N(8.33f) + centerX, hm.N(8.33f) + centerY, (hm.N(8.33f) + centerX) - (hm.N(16.66f) * d), (hm.N(8.33f) + centerY) - (hm.N(16.66f) * d), paint);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return hm.L(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hm.L(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.c.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
