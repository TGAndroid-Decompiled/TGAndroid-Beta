package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public final class u19 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public u19() {
        a();
    }

    public final void a() {
        int M = hl.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, hl.O(4.98f));
        this.a.lineTo(hl.O(4.95f), hl.O(9.0f));
        this.a.lineTo(M - hl.O(4.95f), hl.O(9.0f));
        this.a.lineTo(f, hl.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.O(1.0f));
        this.c = hl.p;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c != hl.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(hl.O(7.56f), hl.O(8.0f), hl.M(18.0f) - hl.O(7.56f), hl.O(11.1f), paint);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return hl.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hl.M(18.0f);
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
