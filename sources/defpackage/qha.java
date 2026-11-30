package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class qha extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final dia c;

    public qha(dia diaVar) {
        this.c = diaVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = hl.M(25.0f);
        dia diaVar = this.c;
        float min = Math.min(bounds.top, diaVar.r1 - diaVar.l1.getY());
        int v0 = xrb.v0(xrb.h5, diaVar.J0);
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
