package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class sia extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final fja c;

    public sia(fja fjaVar) {
        this.c = fjaVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = gl.M(25.0f);
        fja fjaVar = this.c;
        float min = Math.min(bounds.top, fjaVar.n1 - fjaVar.h1.getY());
        int v0 = zsb.v0(zsb.h5, fjaVar.H0);
        Paint paint = this.a;
        paint.setColor(v0);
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
