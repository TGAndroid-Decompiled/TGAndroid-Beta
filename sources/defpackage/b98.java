package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class b98 extends Drawable {
    public static final int j = 0;
    public float a = pl.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final cm i;

    public b98(int i, int i2, int i3, long j2) {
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
        cm cmVar = new cm(pl.M(14.0f), null);
        this.i = cmVar;
        cmVar.j(j2, false);
    }

    public static b98 a(int i, int i2) {
        qg7 qg7Var = null;
        if (i2 < 7) {
            int[] iArr = wtb.r8;
            return new b98(wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false));
        }
        rg7 rg7Var = ah7.s1(i).H3;
        if (rg7Var != null) {
            qg7Var = rg7Var.d(i2);
        }
        return b(qg7Var, false);
    }

    public static b98 b(qg7 qg7Var, boolean z) {
        int g;
        int i;
        if (qg7Var == null) {
            return new b98(0, 0, 0);
        }
        int f = qg7Var.f();
        if (z && !qg7Var.o(wtb.I.o())) {
            g = qg7Var.f();
        } else {
            g = qg7Var.g();
        }
        if (z) {
            i = qg7Var.f();
        } else {
            i = qg7Var.i();
        }
        return new b98(f, g, i);
    }

    public static b98 c(int i, int i2) {
        qg7 d;
        rg7 rg7Var = ah7.s1(i).I3;
        if (rg7Var == null) {
            d = null;
        } else {
            d = rg7Var.d(i2);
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
            RectF rectF = pl.P;
            rectF.set(this.a - pl.M(3.66f), this.a - pl.M(3.66f), this.a + pl.M(3.66f), this.a + pl.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, pl.M(2.33f), pl.M(2.33f), this.f);
        }
        canvas.restore();
        cm cmVar = this.i;
        if (cmVar != null) {
            int M = pl.M(14.0f) / 2;
            cmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            cmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        cm cmVar = this.i;
        if (view == null) {
            if (cmVar != null) {
                cmVar.b();
                cmVar.l(null);
                return;
            }
            return;
        }
        if (cmVar != null) {
            cmVar.l(view);
        }
        view.addOnAttachStateChangeListener(new fd(this, (byte) 13));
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

    public b98(int i, int i2, int i3) {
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
