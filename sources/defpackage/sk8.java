package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sk8 extends Drawable {
    public static final int j = 0;
    public float a = an.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final nn i;

    public sk8(int i, int i2, int i3, long j2) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        d();
        nn nnVar = new nn(an.M(14.0f), null);
        this.i = nnVar;
        nnVar.j(j2, false);
    }

    public static sk8 a(int i, int i2) {
        aq7 aq7Var = null;
        if (i2 < 7) {
            int[] iArr = ord.l8;
            return new sk8(ord.v0(null, iArr[i2], false), ord.v0(null, iArr[i2], false), ord.v0(null, iArr[i2], false));
        }
        bq7 bq7Var = kq7.w1(i).K3;
        if (bq7Var != null) {
            aq7Var = bq7Var.d(i2);
        }
        return b(aq7Var, false);
    }

    public static sk8 b(aq7 aq7Var, boolean z) {
        int g;
        int i;
        if (aq7Var == null) {
            return new sk8(0, 0, 0);
        }
        int f = aq7Var.f();
        if (z && !aq7Var.o(ord.I.o())) {
            g = aq7Var.f();
        } else {
            g = aq7Var.g();
        }
        if (z) {
            i = aq7Var.f();
        } else {
            i = aq7Var.i();
        }
        return new sk8(f, g, i);
    }

    public static sk8 c(int i, int i2) {
        aq7 d;
        bq7 bq7Var = kq7.w1(i).L3;
        if (bq7Var == null) {
            d = null;
        } else {
            d = bq7Var.d(i2);
        }
        return b(d, true);
    }

    public final void d() {
        this.h.rewind();
        Path path = this.h;
        float f = this.a;
        path.addCircle(f, f, f, Path.Direction.CW);
        this.g.rewind();
        this.g.moveTo(this.a * 2.0f, 0.0f);
        Path path2 = this.g;
        float f2 = this.a;
        path2.lineTo(f2 * 2.0f, f2 * 2.0f);
        this.g.lineTo(0.0f, this.a * 2.0f);
        this.g.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(getBounds().centerX() - this.a, getBounds().centerY() - this.a);
        Paint paint = this.c;
        if (paint != null) {
            float f = this.a;
            canvas.drawCircle(f, f, f, paint);
        }
        canvas.clipPath(this.h);
        canvas.drawPaint(this.d);
        canvas.drawPath(this.g, this.e);
        if (this.b) {
            RectF rectF = an.P;
            rectF.set(this.a - an.M(3.66f), this.a - an.M(3.66f), this.a + an.M(3.66f), this.a + an.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, an.M(2.33f), an.M(2.33f), this.f);
        }
        canvas.restore();
        nn nnVar = this.i;
        if (nnVar != null) {
            int M = an.M(14.0f) / 2;
            nnVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            nnVar.draw(canvas);
        }
    }

    public final void e(View view) {
        nn nnVar = this.i;
        if (view == null) {
            if (nnVar != null) {
                nnVar.b();
                nnVar.l(null);
                return;
            }
            return;
        }
        if (nnVar != null) {
            nnVar.l(view);
        }
        view.addOnAttachStateChangeListener(new ke(this, (byte) 13));
    }

    public final void f(float f, int i) {
        if (this.c == null) {
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        this.c.setStrokeWidth(f);
        this.c.setColor(i);
    }

    @Override
    public final int getIntrinsicHeight() {
        return (int) (this.a * 2.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a * 2.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public sk8(int i, int i2, int i3) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        this.i = null;
        d();
    }
}
