package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public final class f69 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public f69() {
        a();
    }

    public final void a() {
        int M = am.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, am.O(4.98f));
        this.a.lineTo(am.O(4.95f), am.O(9.0f));
        this.a.lineTo(M - am.O(4.95f), am.O(9.0f));
        this.a.lineTo(f, am.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.O(1.0f));
        this.c = am.p;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c != am.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(am.O(7.56f), am.O(8.0f), am.M(18.0f) - am.O(7.56f), am.O(11.1f), paint);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return am.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return am.M(18.0f);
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
