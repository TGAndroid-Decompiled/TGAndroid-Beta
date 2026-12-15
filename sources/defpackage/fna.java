package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class fna extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final tna c;

    public fna(tna tnaVar) {
        this.c = tnaVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = bm.M(25.0f);
        tna tnaVar = this.c;
        float min = Math.min(bounds.top, tnaVar.n1 - tnaVar.h1.getY());
        int u0 = cyb.u0(cyb.b5, tnaVar.H0);
        Paint paint = this.a;
        paint.setColor(u0);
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
