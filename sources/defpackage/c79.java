package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class c79 extends Drawable {
    public final byte a;
    public final byte b;
    public final d79 c;

    public c79(d79 d79Var, int i, int i2) {
        this.c = d79Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = pm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (pm.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (pm.M(f2) / 2), (pm.M(f) / 2) + getBounds().centerX(), (pm.M(f2) / 2) + getBounds().centerY());
        d79 d79Var = this.c;
        d79Var.c.h0(rect);
        d79Var.c.g(canvas);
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
        this.c.c.r1 = colorFilter;
    }
}
