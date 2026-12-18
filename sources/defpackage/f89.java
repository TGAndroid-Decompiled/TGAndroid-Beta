package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class f89 extends Drawable {
    public final jo a;
    public final Paint b;
    public int c;
    public float d;
    public float e;
    public final sl1 f;
    public hn1 g;

    public f89(String str) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = new sl1(this);
        jo joVar = new jo(false, false, false);
        this.a = joVar;
        joVar.setCallback(new lo(this, (byte) 7));
        joVar.t(str, true, true);
        joVar.w(cm.M(11.0f));
        joVar.b = 17;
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
        RectF rectF = cm.P;
        rectF.set(getBounds());
        canvas.save();
        float a = this.f.a(0.1f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Paint paint = this.b;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint);
        paint.setAlpha(alpha);
        int i = this.c;
        jo joVar = this.a;
        joVar.u(i);
        joVar.C = (int) (f * 255.0f);
        joVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        joVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return (int) (this.d * 255.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return cm.M(17.33f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a.d + cm.M(11.0f));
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
