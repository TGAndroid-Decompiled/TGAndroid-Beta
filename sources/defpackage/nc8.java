package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class nc8 extends Drawable {
    public static final int j = 0;
    public float a = nm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final an i;

    public nc8(int i, int i2, int i3, long j2) {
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
        an anVar = new an(nm.M(14.0f), null);
        this.i = anVar;
        anVar.j(j2, false);
    }

    public static nc8 a(int i, int i2) {
        xi7 xi7Var = null;
        if (i2 < 7) {
            int[] iArr = aje.l8;
            return new nc8(aje.v0(null, iArr[i2], false), aje.v0(null, iArr[i2], false), aje.v0(null, iArr[i2], false));
        }
        l01 l01Var = gj7.w1(i).K3;
        if (l01Var != null) {
            xi7Var = l01Var.g(i2);
        }
        return b(xi7Var, false);
    }

    public static nc8 b(xi7 xi7Var, boolean z) {
        int g;
        int i;
        if (xi7Var == null) {
            return new nc8(0, 0, 0);
        }
        int f = xi7Var.f();
        if (z && !xi7Var.o(aje.I.o())) {
            g = xi7Var.f();
        } else {
            g = xi7Var.g();
        }
        if (z) {
            i = xi7Var.f();
        } else {
            i = xi7Var.i();
        }
        return new nc8(f, g, i);
    }

    public static nc8 c(int i, int i2) {
        xi7 g;
        l01 l01Var = gj7.w1(i).L3;
        if (l01Var == null) {
            g = null;
        } else {
            g = l01Var.g(i2);
        }
        return b(g, true);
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
            RectF rectF = nm.P;
            rectF.set(this.a - nm.M(3.66f), this.a - nm.M(3.66f), this.a + nm.M(3.66f), this.a + nm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, nm.M(2.33f), nm.M(2.33f), this.f);
        }
        canvas.restore();
        an anVar = this.i;
        if (anVar != null) {
            int M = nm.M(14.0f) / 2;
            anVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            anVar.draw(canvas);
        }
    }

    public final void e(View view) {
        an anVar = this.i;
        if (view == null) {
            if (anVar != null) {
                anVar.b();
                anVar.l(null);
                return;
            }
            return;
        }
        if (anVar != null) {
            anVar.l(view);
        }
        view.addOnAttachStateChangeListener(new ge(this, (byte) 13));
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

    public nc8(int i, int i2, int i3) {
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
