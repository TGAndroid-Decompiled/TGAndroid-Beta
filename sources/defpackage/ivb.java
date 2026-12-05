package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class ivb extends Drawable {
    public final float[] b;
    private Path a = new Path();
    public boolean c = true;

    public ivb(float f, float f2, float f3, float f4) {
        this.b = r0;
        float M = pl.M(f);
        float M2 = pl.M(f2);
        float M3 = pl.M(f3);
        float M4 = pl.M(f4);
        float[] fArr = {M, M, M2, M2, M3, M3, M4, M4};
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c) {
            this.c = false;
            this.a.reset();
            RectF rectF = pl.P;
            rectF.set(getBounds());
            this.a.addRoundRect(rectF, this.b, Path.Direction.CW);
        }
        canvas.drawPath(this.a, lvb.z);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        this.c = true;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public ivb(float f, float f2) {
        this.b = r0;
        float M = pl.M(f);
        float M2 = pl.M(f2);
        float[] fArr = {M, M, M, M, M2, M2, M2, M2};
    }
}
