package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class gs0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final io g;
    public final io h;

    public gs0(int i) {
        Path path = new Path();
        this.d = path;
        h00 h00Var = new h00(this, (byte) 22);
        k93 k93Var = k93.h;
        this.g = new io(h00Var, 320L, k93Var, 0);
        this.h = new io(new h00(this, (byte) 22), 320L, k93Var, 0);
        this.c = i;
        path.moveTo(-cn.M(6.5f), 0.0f);
        path.lineTo(cn.M(6.5f), 0.0f);
        path.lineTo(0.0f, -cn.M(6.16f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(cn.M(8.0f), cn.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float e = this.g.e(this.e);
        float M = (rectF.right + cn.M(8.0f)) - this.h.f(false, this.f);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(M, pl4.z(1.0f, e, cn.M(6.16f), cn.M(8.0f)));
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
