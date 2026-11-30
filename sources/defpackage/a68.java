package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class a68 extends Drawable {
    public static final int j = 0;
    public float a = gl.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final tl i;

    public a68(int i, int i2, int i3, long j2) {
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
        tl tlVar = new tl(gl.M(14.0f), null);
        this.i = tlVar;
        tlVar.j(j2, false);
    }

    public static a68 a(int i, int i2) {
        sd7 sd7Var = null;
        if (i2 < 7) {
            int[] iArr = pqb.r8;
            return new a68(pqb.w0(null, iArr[i2], false), pqb.w0(null, iArr[i2], false), pqb.w0(null, iArr[i2], false));
        }
        td7 td7Var = ce7.s1(i).F3;
        if (td7Var != null) {
            sd7Var = td7Var.d(i2);
        }
        return b(sd7Var, false);
    }

    public static a68 b(sd7 sd7Var, boolean z) {
        int g;
        int i;
        if (sd7Var == null) {
            return new a68(0, 0, 0);
        }
        int f = sd7Var.f();
        if (z && !sd7Var.o(pqb.I.o())) {
            g = sd7Var.f();
        } else {
            g = sd7Var.g();
        }
        if (z) {
            i = sd7Var.f();
        } else {
            i = sd7Var.i();
        }
        return new a68(f, g, i);
    }

    public static a68 c(int i, int i2) {
        sd7 d;
        td7 td7Var = ce7.s1(i).G3;
        if (td7Var == null) {
            d = null;
        } else {
            d = td7Var.d(i2);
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
            RectF rectF = gl.P;
            rectF.set(this.a - gl.M(3.66f), this.a - gl.M(3.66f), this.a + gl.M(3.66f), this.a + gl.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, gl.M(2.33f), gl.M(2.33f), this.f);
        }
        canvas.restore();
        tl tlVar = this.i;
        if (tlVar != null) {
            int M = gl.M(14.0f) / 2;
            tlVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            tlVar.draw(canvas);
        }
    }

    public final void e(View view) {
        tl tlVar = this.i;
        if (view == null) {
            if (tlVar != null) {
                tlVar.b();
                tlVar.l(null);
                return;
            }
            return;
        }
        if (tlVar != null) {
            tlVar.l(view);
        }
        view.addOnAttachStateChangeListener(new wc(this, (byte) 12));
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

    public a68(int i, int i2, int i3) {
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
