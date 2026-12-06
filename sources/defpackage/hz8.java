package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class hz8 extends Drawable {
    public final zn a;
    public final Paint b;
    public int c;
    public float d;
    public float e;
    public final rk1 f;
    public km1 g;

    public hz8(String str) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = new rk1(this);
        zn znVar = new zn(false, false, false);
        this.a = znVar;
        znVar.setCallback(new bo(this, (byte) 7));
        znVar.t(str, true, true);
        znVar.w(ul.M(11.0f));
        znVar.b = 17;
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
        RectF rectF = ul.P;
        rectF.set(getBounds());
        canvas.save();
        float a = this.f.a(0.1f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Paint paint = this.b;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, ul.M(20.0f), ul.M(20.0f), paint);
        paint.setAlpha(alpha);
        int i = this.c;
        zn znVar = this.a;
        znVar.u(i);
        znVar.C = (int) (f * 255.0f);
        znVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        znVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return (int) (this.d * 255.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return ul.M(17.33f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a.d + ul.M(11.0f));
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
