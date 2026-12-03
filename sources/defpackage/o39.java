package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public final class o39 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public o39() {
        a();
    }

    public final void a() {
        int M = ol.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, ol.O(4.98f));
        this.a.lineTo(ol.O(4.95f), ol.O(9.0f));
        this.a.lineTo(M - ol.O(4.95f), ol.O(9.0f));
        this.a.lineTo(f, ol.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.O(1.0f));
        this.c = ol.p;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c != ol.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(ol.O(7.56f), ol.O(8.0f), ol.M(18.0f) - ol.O(7.56f), ol.O(11.1f), paint);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return ol.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ol.M(18.0f);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
