package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class g0d extends Drawable {
    public final Paint a = new Paint(1);
    public final boolean b;
    public final int c;

    public g0d(int i, boolean z) {
        this.b = z;
        this.c = i;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float exactCenterX = bounds.exactCenterX();
        float exactCenterY = bounds.exactCenterY();
        float min = Math.min(bounds.width(), bounds.height()) / 2.0f;
        Paint paint = this.a;
        paint.setColor(-1);
        canvas.drawCircle(exactCenterX, exactCenterY, min, paint);
        paint.setColor(this.c);
        float f = 0.5927778f * min;
        float f2 = min * 0.14833334f;
        canvas.drawRoundRect(exactCenterX - f, exactCenterY - f2, exactCenterX + f, exactCenterY + f2, f2, f2, paint);
        if (this.b) {
            canvas.drawRoundRect(exactCenterX - f2, exactCenterY - f, exactCenterX + f2, exactCenterY + f, f2, f2, paint);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(18.0f);
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
