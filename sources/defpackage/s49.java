package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class s49 extends Drawable {
    public final byte a;
    public final byte b;
    public final t49 c;

    public s49(t49 t49Var, int i, int i2) {
        this.c = t49Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = hm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int L = centerX - (hm.L(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(L, centerY - (hm.L(f2) / 2), (hm.L(f) / 2) + getBounds().centerX(), (hm.L(f2) / 2) + getBounds().centerY());
        t49 t49Var = this.c;
        t49Var.c.j0(rect);
        t49Var.c.h(canvas, null);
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
