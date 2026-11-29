package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class qga extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final dha c;

    public qga(dha dhaVar) {
        this.c = dhaVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float L = hm.L(25.0f);
        dha dhaVar = this.c;
        float min = Math.min(bounds.top, dhaVar.r1 - dhaVar.l1.getY());
        int v0 = brb.v0(brb.h5, dhaVar.J0);
        Paint paint = this.a;
        paint.setColor(v0);
        this.b.rewind();
        this.b.addRoundRect(bounds.left, min, bounds.right, bounds.bottom + L, L, L, Path.Direction.CW);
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
