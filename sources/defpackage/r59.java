package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class r59 extends Drawable {
    public final byte a;
    public final byte b;
    public final s59 c;

    public r59(s59 s59Var, int i, int i2) {
        this.c = s59Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = hl.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (hl.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (hl.M(f2) / 2), (hl.M(f) / 2) + getBounds().centerX(), (hl.M(f2) / 2) + getBounds().centerY());
        s59 s59Var = this.c;
        s59Var.c.j0(rect);
        s59Var.c.h(canvas, null);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.c.c.setAlpha(i / 255.0f);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.c.p1 = colorFilter;
    }
}
