package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class l49 extends Drawable {
    public final byte a;
    public final byte b;
    public final m49 c;

    public l49(m49 m49Var, int i, int i2) {
        this.c = m49Var;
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
        m49 m49Var = this.c;
        m49Var.c.j0(rect);
        m49Var.c.h(canvas, null);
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
