package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class pq0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final gn g;
    public final gn h;

    public pq0(int i) {
        Path path = new Path();
        this.d = path;
        vz vzVar = new vz(this, (byte) 21);
        a73 a73Var = a73.h;
        this.g = new gn(vzVar, 320L, a73Var, 0);
        this.h = new gn(new vz(this, (byte) 21), 320L, a73Var, 0);
        this.c = i;
        path.moveTo(-bm.M(6.5f), 0.0f);
        path.lineTo(bm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -bm.M(6.16f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(bm.M(8.0f), bm.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float e = this.g.e(this.e);
        float M = (rectF.right + bm.M(8.0f)) - this.h.f(false, this.f);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(M, ho4.z(1.0f, e, bm.M(6.16f), bm.M(8.0f)));
            canvas.drawPath(this.d, paint);
            canvas.restore();
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
