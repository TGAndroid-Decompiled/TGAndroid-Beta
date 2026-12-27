package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class sj9 extends Drawable {
    public final byte a;
    public final byte b;
    public final tj9 c;

    public sj9(tj9 tj9Var, int i, int i2) {
        this.c = tj9Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = an.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (an.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (an.M(f2) / 2), (an.M(f) / 2) + getBounds().centerX(), (an.M(f2) / 2) + getBounds().centerY());
        tj9 tj9Var = this.c;
        tj9Var.c.i0(rect);
        tj9Var.c.g(canvas);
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
