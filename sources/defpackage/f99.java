package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class f99 extends Drawable {
    public final byte a;
    public final byte b;
    public final g99 c;

    public f99(g99 g99Var, int i, int i2) {
        this.c = g99Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = ul.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (ul.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (ul.M(f2) / 2), (ul.M(f) / 2) + getBounds().centerX(), (ul.M(f2) / 2) + getBounds().centerY());
        g99 g99Var = this.c;
        g99Var.c.j0(rect);
        g99Var.c.h(canvas, null);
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
