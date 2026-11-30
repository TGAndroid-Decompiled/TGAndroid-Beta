package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class czc extends Drawable {
    public final Paint a = new Paint(1);
    public final boolean b;
    public final int c;

    public czc(int i, boolean z) {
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
        float f = 0.5f * min;
        float max = Math.max(hl.M(1.0f), min * 0.22f) / 2.0f;
        canvas.drawRoundRect(exactCenterX - f, exactCenterY - max, exactCenterX + f, exactCenterY + max, max, max, paint);
        if (this.b) {
            canvas.drawRoundRect(exactCenterX - max, exactCenterY - f, exactCenterX + max, exactCenterY + f, max, max, paint);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return hl.M(20.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hl.M(20.0f);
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
