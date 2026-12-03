package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class rx8 extends Drawable {
    public final un a;
    public final Paint b;
    public int c;
    public float d;
    public float e;
    public final mk1 f;
    public fm1 g;

    public rx8(String str) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = new mk1(this);
        un unVar = new un(false, false, false);
        this.a = unVar;
        unVar.setCallback(new wn(this, (byte) 7));
        unVar.t(str, true, true);
        unVar.w(pl.M(11.0f));
        unVar.b = 17;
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
        RectF rectF = pl.P;
        rectF.set(getBounds());
        canvas.save();
        float a = this.f.a(0.1f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Paint paint = this.b;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, pl.M(20.0f), pl.M(20.0f), paint);
        paint.setAlpha(alpha);
        int i = this.c;
        un unVar = this.a;
        unVar.u(i);
        unVar.C = (int) (f * 255.0f);
        unVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        unVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return (int) (this.d * 255.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return pl.M(17.33f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a.d + pl.M(11.0f));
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
