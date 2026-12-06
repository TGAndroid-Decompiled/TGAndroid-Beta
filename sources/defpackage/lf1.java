package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class lf1 extends Drawable {
    public final byte a;
    public float b;
    public final Drawable c;
    public final Object d;

    public lf1(Context context, int i) {
        this.a = (byte) 2;
        this.b = 0.75f;
        this.c = f10.e(context, 2131231179);
        hsb hsbVar = new hsb(String.valueOf(i), 8.0f, ul.p1("fonts/num.otf"));
        this.d = hsbVar;
        hsbVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override
    public final void draw(Canvas canvas) {
        float min;
        byte b = this.a;
        Drawable drawable = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                mf1 mf1Var = (mf1) obj;
                int i = mf1Var.e;
                Matrix matrix = mf1Var.i;
                mf1Var.f = getBounds().width();
                RectF rectF = ul.P;
                rectF.set(getBounds());
                mf1Var.a(this.b, canvas, rectF, null);
                xnb xnbVar = (xnb) drawable;
                if (xnbVar != null) {
                    xnbVar.c = mf1Var.a;
                    int i2 = mf1Var.f;
                    float f = (((i << 1) + i2) * mf1Var.g) - i;
                    int i3 = (int) (i2 * 0.5f);
                    int width = getBounds().width();
                    int height = getBounds().height();
                    float f2 = width / xnbVar.e;
                    float f3 = height / xnbVar.f;
                    if (xnbVar.s) {
                        min = Math.max(f2, f3);
                    } else {
                        min = Math.min(f2, f3);
                    }
                    matrix.reset();
                    matrix.setScale(1.0f / min, 0.0f, i / 2.0f, 0.0f);
                    matrix.setTranslate((f - xnbVar.getBounds().left) - (i / min), 0.0f);
                    mf1Var.b.setLocalMatrix(matrix);
                    int i4 = i3 / 2;
                    xnbVar.setBounds(getBounds().centerX() - i4, getBounds().centerY() - i4, getBounds().centerX() + i4, getBounds().centerY() + i4);
                    xnbVar.draw(canvas);
                }
                mf1Var.o.invalidate();
                return;
            case 1:
                float f4 = this.b;
                canvas.drawRoundRect(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, f4, f4, (Paint) obj);
                it3.e(this.c, getBounds().exactCenterX(), getBounds().exactCenterY(), ul.M(36.0f), ul.M(36.0f), 17);
                drawable.draw(canvas);
                return;
            default:
                Rect bounds = getBounds();
                canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                ((hsb) obj).c(bounds.centerX() - (((hsb) obj).c / 2.0f), ul.M(0.15f) + bounds.centerY(), drawable.getAlpha() / 255.0f, -1, canvas);
                canvas.restore();
                return;
        }
    }

    @Override
    public final int getAlpha() {
        switch (this.a) {
            case 2:
                return this.c.getAlpha();
            default:
                return super.getAlpha();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return (int) (this.c.getIntrinsicHeight() * this.b);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return (int) (this.c.getIntrinsicWidth() * this.b);
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 1:
                return -3;
            default:
                return -2;
        }
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                mf1 mf1Var = (mf1) this.d;
                mf1Var.a.setAlpha(i);
                mf1Var.c.setAlpha(i);
                return;
            case 1:
                return;
            default:
                this.c.setAlpha(i);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                this.c.setColorFilter(colorFilter);
                return;
        }
    }

    private final void a(int i) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    public lf1(mf1 mf1Var, xnb xnbVar) {
        this.a = (byte) 0;
        this.d = mf1Var;
        this.c = xnbVar;
    }

    public lf1(Context context, float f) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.d = paint;
        this.c = context.getResources().getDrawable(2131232156);
        paint.setColor(svb.r1(0.1552f, -16777216));
        this.b = f;
    }
}
