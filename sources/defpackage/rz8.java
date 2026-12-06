package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class rz8 implements l35, mm0, u25 {
    public final qz8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final sz8 h;

    public rz8(sz8 sz8Var, qz8 qz8Var) {
        this.h = sz8Var;
        this.a = qz8Var;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        qz8 qz8Var = this.a;
        sz8 sz8Var = this.h;
        if (qz8Var != null) {
            f5 = sz8Var.n;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (sz8Var.b != null && canvas.isHardwareAccelerated()) {
                sz8Var.b.B(f, f2, f3, f4, canvas);
            } else {
                float f6 = sz8Var.m;
                if (f6 > 0.0f) {
                    int r1 = svb.r1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(r1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - sz8Var.m;
            if (f7 > 0.0f) {
                h(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.B(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int a() {
        return i().a();
    }

    @Override
    public final lm0 b() {
        return new lm0(this, this, this);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        qz8 qz8Var;
        sz8 sz8Var = this.h;
        qz8 qz8Var2 = this.a;
        if (qz8Var2 != null) {
            f3 = sz8Var.n;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            g25 g25Var = sz8Var.b;
            if (g25Var == null) {
                g25Var = null;
            }
            g25Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - sz8Var.m;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f4 = f;
                canvas2.translate(-f4, -f2);
                h(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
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
            if (er8.A(qz8Var2)) {
                qz8Var = qz8Var2;
            } else {
                qz8Var = null;
            }
            qz8Var.d(f4, f2, i2, canvas2, rectF2);
            if (i3 < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int e() {
        return i().e();
    }

    @Override
    public final int f() {
        return i().f();
    }

    @Override
    public final boolean g() {
        g25 g25Var = this.h.b;
        qz8 qz8Var = null;
        if (g25Var == null) {
            g25Var = null;
        }
        qz8 qz8Var2 = this.a;
        if (er8.A(qz8Var2)) {
            qz8Var = qz8Var2;
        }
        if (g25Var != null && g25Var.e() > 1) {
            if (qz8Var2 == null || (qz8Var != null && qz8Var.g())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        sz8 sz8Var = this.h;
        boolean z = sz8Var.k;
        Paint paint = this.b;
        if (z) {
            if (sz8Var.l != null) {
                float f9 = f - f6;
                float f10 = f2 - f6;
                float f11 = f3 + f6;
                float f12 = f4 + f6;
                int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas.saveLayerAlpha(f9, f10, f11, f12, (int) (f5 * 255.0f));
                    f8 = f11;
                    f7 = f12;
                } else {
                    f7 = f12;
                    f8 = f11;
                }
                sz8Var.l.B(f9, f10, f8, f7, canvas);
                if (i < 0) {
                    canvas.restore();
                    return;
                }
                return;
            }
            float f13 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f13);
            if (this.d == null || this.e != sz8Var.j || this.f != max) {
                this.e = sz8Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, svb.r1(0.8f, sz8Var.j), sz8Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (f5 * 255.0f));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f13 / 2.0f) + f6, iq1.y(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(svb.r1(f5, sz8Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final u25 i() {
        g25 g25Var = this.h.b;
        qz8 qz8Var = null;
        if (g25Var == null) {
            g25Var = null;
        }
        qz8 qz8Var2 = this.a;
        if (er8.A(qz8Var2)) {
            qz8Var = qz8Var2;
        }
        if (qz8Var != null && g25Var.e() >= qz8Var.e()) {
            return qz8Var;
        }
        return g25Var;
    }

    @Override
    public final void c(lm0 lm0Var) {
    }
}
