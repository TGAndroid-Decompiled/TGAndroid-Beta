package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class di9 extends Drawable {
    public final byte a;
    public final byte b;
    public final ei9 c;

    public di9(ei9 ei9Var, int i, int i2) {
        this.c = ei9Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = cm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (cm.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (cm.M(f2) / 2), (cm.M(f) / 2) + getBounds().centerX(), (cm.M(f2) / 2) + getBounds().centerY());
        ei9 ei9Var = this.c;
        ei9Var.c.i0(rect);
        ei9Var.c.g(canvas);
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
