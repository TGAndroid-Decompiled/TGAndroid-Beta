package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class p98 extends Drawable {
    public static final int j = 0;
    public float a = pm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final cn i;

    public p98(int i, int i2, int i3, long j2) {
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
        cn cnVar = new cn(pm.M(14.0f), null);
        this.i = cnVar;
        cnVar.j(j2, false);
    }

    public static p98 a(int i, int i2) {
        wf7 wf7Var = null;
        if (i2 < 7) {
            int[] iArr = ave.l8;
            return new p98(ave.v0(null, iArr[i2], false), ave.v0(null, iArr[i2], false), ave.v0(null, iArr[i2], false));
        }
        a01 a01Var = gg7.w1(i).K3;
        if (a01Var != null) {
            wf7Var = a01Var.g(i2);
        }
        return b(wf7Var, false);
    }

    public static p98 b(wf7 wf7Var, boolean z) {
        int g;
        int i;
        if (wf7Var == null) {
            return new p98(0, 0, 0);
        }
        int f = wf7Var.f();
        if (z && !wf7Var.o(ave.I.o())) {
            g = wf7Var.f();
        } else {
            g = wf7Var.g();
        }
        if (z) {
            i = wf7Var.f();
        } else {
            i = wf7Var.i();
        }
        return new p98(f, g, i);
    }

    public static p98 c(int i, int i2) {
        wf7 g;
        a01 a01Var = gg7.w1(i).L3;
        if (a01Var == null) {
            g = null;
        } else {
            g = a01Var.g(i2);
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
            RectF rectF = pm.P;
            rectF.set(this.a - pm.M(3.66f), this.a - pm.M(3.66f), this.a + pm.M(3.66f), this.a + pm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, pm.M(2.33f), pm.M(2.33f), this.f);
        }
        canvas.restore();
        cn cnVar = this.i;
        if (cnVar != null) {
            int M = pm.M(14.0f) / 2;
            cnVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            cnVar.draw(canvas);
        }
    }

    public final void e(View view) {
        cn cnVar = this.i;
        if (view == null) {
            if (cnVar != null) {
                cnVar.b();
                cnVar.l(null);
                return;
            }
            return;
        }
        if (cnVar != null) {
            cnVar.l(view);
        }
        view.addOnAttachStateChangeListener(new ie(this, (byte) 13));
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

    public p98(int i, int i2, int i3) {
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
