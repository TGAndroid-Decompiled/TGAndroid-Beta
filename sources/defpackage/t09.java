package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public final class t09 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public t09() {
        a();
    }

    public final void a() {
        int L = hm.L(18.0f);
        this.a.reset();
        float f = L >> 1;
        this.a.moveTo(f, hm.N(4.98f));
        this.a.lineTo(hm.N(4.95f), hm.N(9.0f));
        this.a.lineTo(L - hm.N(4.95f), hm.N(9.0f));
        this.a.lineTo(f, hm.N(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hm.N(1.0f));
        this.c = hm.p;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c != hm.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(hm.N(7.56f), hm.N(8.0f), hm.L(18.0f) - hm.N(7.56f), hm.N(11.1f), paint);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return hm.L(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hm.L(18.0f);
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
