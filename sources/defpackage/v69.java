package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class v69 extends Drawable {
    public final byte a;
    public final byte b;
    public final w69 c;

    public v69(w69 w69Var, int i, int i2) {
        this.c = w69Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = gl.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (gl.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (gl.M(f2) / 2), (gl.M(f) / 2) + getBounds().centerX(), (gl.M(f2) / 2) + getBounds().centerY());
        w69 w69Var = this.c;
        w69Var.c.j0(rect);
        w69Var.c.h(canvas, null);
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
