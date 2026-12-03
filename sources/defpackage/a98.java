package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class a98 extends Drawable {
    public static final int j = 0;
    public float a = ol.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final bm i;

    public a98(int i, int i2, int i3, long j2) {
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
        bm bmVar = new bm(ol.M(14.0f), null);
        this.i = bmVar;
        bmVar.j(j2, false);
    }

    public static a98 a(int i, int i2) {
        og7 og7Var = null;
        if (i2 < 7) {
            int[] iArr = wtb.r8;
            return new a98(wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false));
        }
        pg7 pg7Var = yg7.s1(i).F3;
        if (pg7Var != null) {
            og7Var = pg7Var.d(i2);
        }
        return b(og7Var, false);
    }

    public static a98 b(og7 og7Var, boolean z) {
        int g;
        int i;
        if (og7Var == null) {
            return new a98(0, 0, 0);
        }
        int f = og7Var.f();
        if (z && !og7Var.o(wtb.I.o())) {
            g = og7Var.f();
        } else {
            g = og7Var.g();
        }
        if (z) {
            i = og7Var.f();
        } else {
            i = og7Var.i();
        }
        return new a98(f, g, i);
    }

    public static a98 c(int i, int i2) {
        og7 d;
        pg7 pg7Var = yg7.s1(i).G3;
        if (pg7Var == null) {
            d = null;
        } else {
            d = pg7Var.d(i2);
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
            RectF rectF = ol.P;
            rectF.set(this.a - ol.M(3.66f), this.a - ol.M(3.66f), this.a + ol.M(3.66f), this.a + ol.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, ol.M(2.33f), ol.M(2.33f), this.f);
        }
        canvas.restore();
        bm bmVar = this.i;
        if (bmVar != null) {
            int M = ol.M(14.0f) / 2;
            bmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            bmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        bm bmVar = this.i;
        if (view == null) {
            if (bmVar != null) {
                bmVar.b();
                bmVar.l(null);
                return;
            }
            return;
        }
        if (bmVar != null) {
            bmVar.l(view);
        }
        view.addOnAttachStateChangeListener(new ed(this, (byte) 13));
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

    public a98(int i, int i2, int i3) {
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
