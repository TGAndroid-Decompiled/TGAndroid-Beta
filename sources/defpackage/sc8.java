package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sc8 extends Drawable {
    public static final int j = 0;
    public float a = bm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final om i;

    public sc8(int i, int i2, int i3, long j2) {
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
        om omVar = new om(bm.M(14.0f), null);
        this.i = omVar;
        omVar.j(j2, false);
    }

    public static sc8 a(int i, int i2) {
        bj7 bj7Var = null;
        if (i2 < 7) {
            int[] iArr = eyb.l8;
            return new sc8(eyb.v0(null, iArr[i2], false), eyb.v0(null, iArr[i2], false), eyb.v0(null, iArr[i2], false));
        }
        cj7 cj7Var = mj7.s1(i).H3;
        if (cj7Var != null) {
            bj7Var = cj7Var.d(i2);
        }
        return b(bj7Var, false);
    }

    public static sc8 b(bj7 bj7Var, boolean z) {
        int g;
        int i;
        if (bj7Var == null) {
            return new sc8(0, 0, 0);
        }
        int f = bj7Var.f();
        if (z && !bj7Var.o(eyb.I.o())) {
            g = bj7Var.f();
        } else {
            g = bj7Var.g();
        }
        if (z) {
            i = bj7Var.f();
        } else {
            i = bj7Var.i();
        }
        return new sc8(f, g, i);
    }

    public static sc8 c(int i, int i2) {
        bj7 d;
        cj7 cj7Var = mj7.s1(i).I3;
        if (cj7Var == null) {
            d = null;
        } else {
            d = cj7Var.d(i2);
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
            RectF rectF = bm.P;
            rectF.set(this.a - bm.M(3.66f), this.a - bm.M(3.66f), this.a + bm.M(3.66f), this.a + bm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, bm.M(2.33f), bm.M(2.33f), this.f);
        }
        canvas.restore();
        om omVar = this.i;
        if (omVar != null) {
            int M = bm.M(14.0f) / 2;
            omVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            omVar.draw(canvas);
        }
    }

    public final void e(View view) {
        om omVar = this.i;
        if (view == null) {
            if (omVar != null) {
                omVar.b();
                omVar.l(null);
                return;
            }
            return;
        }
        if (omVar != null) {
            omVar.l(view);
        }
        view.addOnAttachStateChangeListener(new id(this, (byte) 13));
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

    public sc8(int i, int i2, int i3) {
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
