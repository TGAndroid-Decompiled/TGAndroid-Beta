package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class gm9 extends Drawable {
    public int a = 255;
    public final View b;
    public final wvc c;
    public final RectF d;
    public final float e;
    public final float f;

    public gm9(View view, wvc wvcVar, RectF rectF, float f, float f2) {
        this.b = view;
        this.c = wvcVar;
        this.d = rectF;
        this.e = f;
        this.f = f2;
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        View view = this.b;
        canvas.translate(-view.getX(), -view.getY());
        this.c.k(canvas, this.d, Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.a / 255.0f));
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
