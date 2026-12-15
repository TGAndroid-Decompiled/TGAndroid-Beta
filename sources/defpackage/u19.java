package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class u19 implements d55, sm0, m45 {
    public final t19 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final v19 h;

    public u19(v19 v19Var, t19 t19Var) {
        this.h = v19Var;
        this.a = t19Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        t19 t19Var = this.a;
        v19 v19Var = this.h;
        if (t19Var != null) {
            f5 = v19Var.n;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (v19Var.b != null && canvas.isHardwareAccelerated()) {
                v19Var.b.J(f, f2, f3, f4, canvas);
            } else {
                float f6 = v19Var.m;
                if (f6 > 0.0f) {
                    int p1 = cyb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - v19Var.m;
            if (f7 > 0.0f) {
                h(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.J(f, f2, f3, f4, canvas);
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
    public final rm0 b() {
        return new rm0(this, this, this);
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        t19 t19Var;
        v19 v19Var = this.h;
        t19 t19Var2 = this.a;
        if (t19Var2 != null) {
            f3 = v19Var.n;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            z35 z35Var = v19Var.b;
            if (z35Var == null) {
                z35Var = null;
            }
            z35Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - v19Var.m;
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
            if (ct8.B(t19Var2)) {
                t19Var = t19Var2;
            } else {
                t19Var = null;
            }
            t19Var.d(f4, f2, i2, canvas2, rectF2);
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
        z35 z35Var = this.h.b;
        t19 t19Var = null;
        if (z35Var == null) {
            z35Var = null;
        }
        t19 t19Var2 = this.a;
        if (ct8.B(t19Var2)) {
            t19Var = t19Var2;
        }
        if (z35Var != null && z35Var.e() > 1) {
            if (t19Var2 == null || (t19Var != null && t19Var.g())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        v19 v19Var = this.h;
        boolean z = v19Var.k;
        Paint paint = this.b;
        if (z) {
            if (v19Var.l != null) {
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
                v19Var.l.J(f9, f10, f8, f7, canvas);
                if (i < 0) {
                    canvas.restore();
                    return;
                }
                return;
            }
            float f13 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f13);
            if (this.d == null || this.e != v19Var.j || this.f != max) {
                this.e = v19Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, cyb.p1(0.8f, v19Var.j), v19Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (f5 * 255.0f));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f13 / 2.0f) + f6, ds1.y(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(cyb.p1(f5, v19Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final m45 i() {
        z35 z35Var = this.h.b;
        t19 t19Var = null;
        if (z35Var == null) {
            z35Var = null;
        }
        t19 t19Var2 = this.a;
        if (ct8.B(t19Var2)) {
            t19Var = t19Var2;
        }
        if (t19Var != null && z35Var.e() >= t19Var.e()) {
            return t19Var;
        }
        return z35Var;
    }

    @Override
    public final void c(rm0 rm0Var) {
    }
}
