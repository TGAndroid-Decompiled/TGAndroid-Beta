package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class t29 implements v65, jn0, e65 {
    public final s29 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final u29 h;

    public t29(u29 u29Var, s29 s29Var) {
        this.h = u29Var;
        this.a = s29Var;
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
        s29 s29Var;
        u29 u29Var = this.h;
        s29 s29Var2 = this.a;
        if (s29Var2 != null) {
            f3 = u29Var.m;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            r55 r55Var = u29Var.b;
            if (r55Var == null) {
                r55Var = null;
            }
            r55Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - u29Var.l;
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
            if (nu8.B(s29Var2)) {
                s29Var = s29Var2;
            } else {
                s29Var = null;
            }
            s29Var.d(f4, f2, i2, canvas2, rectF2);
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
        r55 r55Var = this.h.b;
        s29 s29Var = null;
        if (r55Var == null) {
            r55Var = null;
        }
        s29 s29Var2 = this.a;
        if (nu8.B(s29Var2)) {
            s29Var = s29Var2;
        }
        if (r55Var != null && r55Var.e() > 1) {
            if (s29Var2 == null || (s29Var != null && s29Var.h())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        u29 u29Var = this.h;
        boolean z = u29Var.k;
        Paint paint = this.b;
        if (z) {
            float f7 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f7);
            if (this.d == null || this.e != u29Var.j || this.f != max) {
                this.e = u29Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, yle.q1(0.8f, u29Var.j), u29Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (255.0f * f5));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, oq1.x(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(yle.q1(f5, u29Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final e65 j() {
        r55 r55Var = this.h.b;
        s29 s29Var = null;
        if (r55Var == null) {
            r55Var = null;
        }
        s29 s29Var2 = this.a;
        if (nu8.B(s29Var2)) {
            s29Var = s29Var2;
        }
        if (s29Var != null && r55Var.e() >= s29Var.e()) {
            return s29Var;
        }
        return r55Var;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        s29 s29Var = this.a;
        u29 u29Var = this.h;
        if (s29Var != null) {
            f5 = u29Var.m;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (u29Var.b != null && canvas.isHardwareAccelerated()) {
                u29Var.b.n(f, f2, f3, f4, canvas);
            } else {
                float f6 = u29Var.l;
                if (f6 > 0.0f) {
                    int q1 = yle.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - u29Var.l;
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
