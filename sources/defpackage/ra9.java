package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class ra9 extends Drawable {
    public final byte a;
    public final byte b;
    public final sa9 c;

    public ra9(sa9 sa9Var, int i, int i2) {
        this.c = sa9Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = nm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (nm.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (nm.M(f2) / 2), (nm.M(f) / 2) + getBounds().centerX(), (nm.M(f2) / 2) + getBounds().centerY());
        sa9 sa9Var = this.c;
        sa9Var.c.h0(rect);
        sa9Var.c.g(canvas);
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
