package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class sla extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final gma c;

    public sla(gma gmaVar) {
        this.c = gmaVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = am.M(25.0f);
        gma gmaVar = this.c;
        float min = Math.min(bounds.top, gmaVar.n1 - gmaVar.h1.getY());
        int w0 = jwb.w0(jwb.h5, gmaVar.H0);
        Paint paint = this.a;
        paint.setColor(w0);
        this.b.rewind();
        this.b.addRoundRect(bounds.left, min, bounds.right, bounds.bottom + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(bounds);
        canvas.drawPath(this.b, paint);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
