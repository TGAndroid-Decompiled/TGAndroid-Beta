package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class c19 implements u65, jn0, d65 {
    public final b19 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final d19 h;

    public c19(d19 d19Var, b19 b19Var) {
        this.h = d19Var;
        this.a = b19Var;
    }

    @Override
    public final int a() {
        return j().a();
    }

    @Override
    public final in0 b() {
        return new in0(this, this, this);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        b19 b19Var;
        d19 d19Var = this.h;
        b19 b19Var2 = this.a;
        if (b19Var2 != null) {
            f3 = d19Var.m;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            q55 q55Var = d19Var.b;
            if (q55Var == null) {
                q55Var = null;
            }
            q55Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - d19Var.l;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f4 = f;
                canvas2.translate(-f4, -f2);
                i(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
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
            if (vs8.B(b19Var2)) {
                b19Var = b19Var2;
            } else {
                b19Var = null;
            }
            b19Var.d(f4, f2, i2, canvas2, rectF2);
            if (i3 < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int e() {
        return j().e();
    }

    @Override
    public final int f() {
        return j().f();
    }

    @Override
    public final boolean h() {
        q55 q55Var = this.h.b;
        b19 b19Var = null;
        if (q55Var == null) {
            q55Var = null;
        }
        b19 b19Var2 = this.a;
        if (vs8.B(b19Var2)) {
            b19Var = b19Var2;
        }
        if (q55Var != null && q55Var.e() > 1) {
            if (b19Var2 == null || (b19Var != null && b19Var.h())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        d19 d19Var = this.h;
        boolean z = d19Var.k;
        Paint paint = this.b;
        if (z) {
            float f7 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f7);
            if (this.d == null || this.e != d19Var.j || this.f != max) {
                this.e = d19Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, aje.q1(0.8f, d19Var.j), d19Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (255.0f * f5));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, mq1.x(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(aje.q1(f5, d19Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final d65 j() {
        q55 q55Var = this.h.b;
        b19 b19Var = null;
        if (q55Var == null) {
            q55Var = null;
        }
        b19 b19Var2 = this.a;
        if (vs8.B(b19Var2)) {
            b19Var = b19Var2;
        }
        if (b19Var != null && q55Var.e() >= b19Var.e()) {
            return b19Var;
        }
        return q55Var;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        b19 b19Var = this.a;
        d19 d19Var = this.h;
        if (b19Var != null) {
            f5 = d19Var.m;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (d19Var.b != null && canvas.isHardwareAccelerated()) {
                d19Var.b.n(f, f2, f3, f4, canvas);
            } else {
                float f6 = d19Var.l;
                if (f6 > 0.0f) {
                    int q1 = aje.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - d19Var.l;
            if (f7 > 0.0f) {
                i(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.n(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void c(in0 in0Var) {
    }
}
