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
public final class of1 extends Drawable {
    public final byte a;
    public float b;
    public final Drawable c;
    public final Object d;

    public of1(Context context, int i) {
        this.a = (byte) 2;
        this.b = 0.75f;
        this.c = j10.e(context, 2131231179);
        ysb ysbVar = new ysb(String.valueOf(i), 8.0f, am.q1("fonts/num.otf"));
        this.d = ysbVar;
        ysbVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override
    public final void draw(Canvas canvas) {
        float min;
        byte b = this.a;
        Drawable drawable = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                pf1 pf1Var = (pf1) obj;
                int i = pf1Var.e;
                Matrix matrix = pf1Var.i;
                pf1Var.f = getBounds().width();
                RectF rectF = am.P;
                rectF.set(getBounds());
                pf1Var.a(this.b, canvas, rectF, null);
                pob pobVar = (pob) drawable;
                if (pobVar != null) {
                    pobVar.c = pf1Var.a;
                    int i2 = pf1Var.f;
                    float f = (((i << 1) + i2) * pf1Var.g) - i;
                    int i3 = (int) (i2 * 0.5f);
                    int width = getBounds().width();
                    int height = getBounds().height();
                    float f2 = width / pobVar.e;
                    float f3 = height / pobVar.f;
                    if (pobVar.s) {
                        min = Math.max(f2, f3);
                    } else {
                        min = Math.min(f2, f3);
                    }
                    matrix.reset();
                    matrix.setScale(1.0f / min, 0.0f, i / 2.0f, 0.0f);
                    matrix.setTranslate((f - pobVar.getBounds().left) - (i / min), 0.0f);
                    pf1Var.b.setLocalMatrix(matrix);
                    int i4 = i3 / 2;
                    pobVar.setBounds(getBounds().centerX() - i4, getBounds().centerY() - i4, getBounds().centerX() + i4, getBounds().centerY() + i4);
                    pobVar.draw(canvas);
                }
                pf1Var.o.invalidate();
                return;
            case 1:
                float f4 = this.b;
                canvas.drawRoundRect(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, f4, f4, (Paint) obj);
                kt3.e(this.c, getBounds().exactCenterX(), getBounds().exactCenterY(), am.M(36.0f), am.M(36.0f), 17);
                drawable.draw(canvas);
                return;
            default:
                Rect bounds = getBounds();
                canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                ((ysb) obj).c(bounds.centerX() - (((ysb) obj).c / 2.0f), am.M(0.15f) + bounds.centerY(), drawable.getAlpha() / 255.0f, -1, canvas);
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
                pf1 pf1Var = (pf1) this.d;
                pf1Var.a.setAlpha(i);
                pf1Var.c.setAlpha(i);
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

    public of1(pf1 pf1Var, pob pobVar) {
        this.a = (byte) 0;
        this.d = pf1Var;
        this.c = pobVar;
    }

    public of1(Context context, float f) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.d = paint;
        this.c = context.getResources().getDrawable(2131232158);
        paint.setColor(jwb.r1(0.1552f, -16777216));
        this.b = f;
    }
}
