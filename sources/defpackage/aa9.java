package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class aa9 implements cb5, jo0, la5 {
    public final z99 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final ba9 h;

    public aa9(ba9 ba9Var, z99 z99Var) {
        this.h = ba9Var;
        this.a = z99Var;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final io0 b() {
        return new io0(this, this, this);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        z99 z99Var;
        ba9 ba9Var = this.h;
        z99 z99Var2 = this.a;
        if (z99Var2 != null) {
            f3 = ba9Var.m;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            y95 y95Var = ba9Var.b;
            if (y95Var == null) {
                y95Var = null;
            }
            y95Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - ba9Var.l;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f4 = f;
                canvas2.translate(-f4, -f2);
                j(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
                canvas2.restore();
            } else {
                f4 = f;
            }
        } else {
            f4 = f;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        if (f3 > 0.0f) {
            if (i3 < 0) {
                canvas2.saveLayerAlpha(null, (int) (f3 * 255.0f));
            }
            if (j19.B(z99Var2)) {
                z99Var = z99Var2;
            } else {
                z99Var = null;
            }
            z99Var.d(f4, f2, i2, canvas2, rectF2);
            if (i3 < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int e() {
        return k().e();
    }

    @Override
    public final int g() {
        return k().g();
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        z99 z99Var = this.a;
        ba9 ba9Var = this.h;
        if (z99Var != null) {
            f5 = ba9Var.m;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (ba9Var.b != null && canvas.isHardwareAccelerated()) {
                ba9Var.b.h(f, f2, f3, f4, canvas);
            } else {
                float f6 = ba9Var.l;
                if (f6 > 0.0f) {
                    int q1 = l8c.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - ba9Var.l;
            if (f7 > 0.0f) {
                j(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.h(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean i() {
        y95 y95Var = this.h.b;
        z99 z99Var = null;
        if (y95Var == null) {
            y95Var = null;
        }
        z99 z99Var2 = this.a;
        if (j19.B(z99Var2)) {
            z99Var = z99Var2;
        }
        if (y95Var != null && y95Var.e() > 1) {
            if (z99Var2 == null || (z99Var != null && z99Var.i())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        ba9 ba9Var = this.h;
        boolean z = ba9Var.k;
        Paint paint = this.b;
        if (z) {
            float f7 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f7);
            if (this.d == null || this.e != ba9Var.j || this.f != max) {
                this.e = ba9Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, l8c.q1(0.8f, ba9Var.j), ba9Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (255.0f * f5));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, ds1.x(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(l8c.q1(f5, ba9Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final la5 k() {
        y95 y95Var = this.h.b;
        z99 z99Var = null;
        if (y95Var == null) {
            y95Var = null;
        }
        z99 z99Var2 = this.a;
        if (j19.B(z99Var2)) {
            z99Var = z99Var2;
        }
        if (z99Var != null && y95Var.e() >= z99Var.e()) {
            return z99Var;
        }
        return y95Var;
    }

    @Override
    public final void c(io0 io0Var) {
    }
}
