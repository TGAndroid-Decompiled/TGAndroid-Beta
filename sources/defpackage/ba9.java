package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class ba9 extends Drawable {
    public final byte a;
    public final byte b;
    public final ca9 c;

    public ba9(ca9 ca9Var, int i, int i2) {
        this.c = ca9Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = am.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (am.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (am.M(f2) / 2), (am.M(f) / 2) + getBounds().centerX(), (am.M(f2) / 2) + getBounds().centerY());
        ca9 ca9Var = this.c;
        ca9Var.c.j0(rect);
        ca9Var.c.h(canvas, null);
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
