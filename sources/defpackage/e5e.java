package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class e5e extends Drawable {
    public final Drawable a;
    public final Paint b = new Paint(1);
    public final RectF c = new RectF();

    public e5e(Context context) {
        this.a = w50.e(context, 2131231917);
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = this.b;
        canvas.drawRoundRect(this.c, an.M(10.0f), an.M(10.0f), paint);
        this.a.draw(canvas);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(rect);
        int centerX = rect.centerX() - an.M(12.0f);
        int centerY = rect.centerY() - an.M(12.0f);
        this.a.setBounds(centerX, centerY, an.M(24.0f) + centerX, an.M(24.0f) + centerY);
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
