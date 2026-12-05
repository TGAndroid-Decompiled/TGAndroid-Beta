package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class gq0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final um g;
    public final um h;

    public gq0(int i) {
        Path path = new Path();
        this.d = path;
        f00 f00Var = new f00(this, (byte) 20);
        j63 j63Var = j63.h;
        this.g = new um(f00Var, 320L, j63Var, 0);
        this.h = new um(new f00(this, (byte) 20), 320L, j63Var, 0);
        this.c = i;
        path.moveTo(-pl.M(6.5f), 0.0f);
        path.lineTo(pl.M(6.5f), 0.0f);
        path.lineTo(0.0f, -pl.M(6.16f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(pl.M(8.0f), pl.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float d = this.g.d(this.e);
        float M = (rectF.right + pl.M(8.0f)) - this.h.e(false, this.f);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(M, tg4.A(1.0f, d, pl.M(6.16f), pl.M(8.0f)));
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
