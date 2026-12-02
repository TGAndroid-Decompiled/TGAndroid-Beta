package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class n79 extends Drawable {
    public final byte a;
    public final byte b;
    public final o79 c;

    public n79(o79 o79Var, int i, int i2) {
        this.c = o79Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = ol.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (ol.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (ol.M(f2) / 2), (ol.M(f) / 2) + getBounds().centerX(), (ol.M(f2) / 2) + getBounds().centerY());
        o79 o79Var = this.c;
        o79Var.c.j0(rect);
        o79Var.c.h(canvas, null);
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
