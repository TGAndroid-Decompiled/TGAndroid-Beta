package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class rq0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final gn g;
    public final gn h;

    public rq0(int i) {
        Path path = new Path();
        this.d = path;
        uz uzVar = new uz(this, (byte) 21);
        f73 f73Var = f73.h;
        this.g = new gn(uzVar, 320L, f73Var, 0);
        this.h = new gn(new uz(this, (byte) 21), 320L, f73Var, 0);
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
        float d = this.g.d(this.e);
        float M = (rectF.right + bm.M(8.0f)) - this.h.e(false, this.f);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(M, go4.z(1.0f, d, bm.M(6.16f), bm.M(8.0f)));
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
