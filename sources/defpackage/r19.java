package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class r19 implements b55, sm0, k45 {
    public final q19 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final s19 h;

    public r19(s19 s19Var, q19 q19Var) {
        this.h = s19Var;
        this.a = q19Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        q19 q19Var = this.a;
        s19 s19Var = this.h;
        if (q19Var != null) {
            f5 = s19Var.n;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (s19Var.b != null && canvas.isHardwareAccelerated()) {
                s19Var.b.J(f, f2, f3, f4, canvas);
            } else {
                float f6 = s19Var.m;
                if (f6 > 0.0f) {
                    int p1 = vxb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - s19Var.m;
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
        q19 q19Var;
        s19 s19Var = this.h;
        q19 q19Var2 = this.a;
        if (q19Var2 != null) {
            f3 = s19Var.n;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            x35 x35Var = s19Var.b;
            if (x35Var == null) {
                x35Var = null;
            }
            x35Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - s19Var.m;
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
            if (zs8.B(q19Var2)) {
                q19Var = q19Var2;
            } else {
                q19Var = null;
            }
            q19Var.d(f4, f2, i2, canvas2, rectF2);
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
        x35 x35Var = this.h.b;
        q19 q19Var = null;
        if (x35Var == null) {
            x35Var = null;
        }
        q19 q19Var2 = this.a;
        if (zs8.B(q19Var2)) {
            q19Var = q19Var2;
        }
        if (x35Var != null && x35Var.e() > 1) {
            if (q19Var2 == null || (q19Var != null && q19Var.g())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        s19 s19Var = this.h;
        boolean z = s19Var.k;
        Paint paint = this.b;
        if (z) {
            if (s19Var.l != null) {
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
                s19Var.l.J(f9, f10, f8, f7, canvas);
                if (i < 0) {
                    canvas.restore();
                    return;
                }
                return;
            }
            float f13 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f13);
            if (this.d == null || this.e != s19Var.j || this.f != max) {
                this.e = s19Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, vxb.p1(0.8f, s19Var.j), s19Var.j, Shader.TileMode.CLAMP);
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
        paint.setColor(vxb.p1(f5, s19Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final k45 i() {
        x35 x35Var = this.h.b;
        q19 q19Var = null;
        if (x35Var == null) {
            x35Var = null;
        }
        q19 q19Var2 = this.a;
        if (zs8.B(q19Var2)) {
            q19Var = q19Var2;
        }
        if (q19Var != null && x35Var.e() >= q19Var.e()) {
            return q19Var;
        }
        return x35Var;
    }

    @Override
    public final void c(rm0 rm0Var) {
    }
}
