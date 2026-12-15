package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class kbc extends Drawable {
    public Paint a;
    public RectF b;

    @Override
    public final void draw(Canvas canvas) {
        RectF rectF = this.b;
        rectF.set(getBounds());
        rectF.inset(bm.M(1.0f), (rectF.height() - bm.M(28.0f)) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), this.a);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
