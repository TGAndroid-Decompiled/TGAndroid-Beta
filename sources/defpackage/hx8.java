package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class hx8 extends Drawable {
    public final wo a;
    public final Paint b;
    public int c;
    public float d;
    public float e;
    public final hk1 f;
    public wl1 g;

    public hx8(String str) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = new hk1(this);
        wo woVar = new wo(false, false, false);
        this.a = woVar;
        woVar.setCallback(new yo(this, (byte) 7));
        woVar.t(str, true, true);
        woVar.w(pm.M(11.0f));
        woVar.b = 17;
        paint.setColor(520093696);
    }

    public final void a(int i) {
        Paint paint = this.b;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidateSelf();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f = this.d * this.e;
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = pm.P;
        rectF.set(getBounds());
        canvas.save();
        float a = this.f.a(0.1f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Paint paint = this.b;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint);
        paint.setAlpha(alpha);
        int i = this.c;
        wo woVar = this.a;
        woVar.u(i);
        woVar.C = (int) (f * 255.0f);
        woVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        woVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return (int) (this.d * 255.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(17.33f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a.d + pm.M(11.0f));
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i / 255.0f;
        invalidateSelf();
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
