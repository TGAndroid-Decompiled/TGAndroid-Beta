package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class i39 implements p55, rm0, y45 {
    public final h39 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final j39 h;

    public i39(j39 j39Var, h39 h39Var) {
        this.h = j39Var;
        this.a = h39Var;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final qm0 b() {
        return new qm0(this, this, this);
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        h39 h39Var;
        j39 j39Var = this.h;
        h39 h39Var2 = this.a;
        if (h39Var2 != null) {
            f3 = j39Var.m;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            l45 l45Var = j39Var.b;
            if (l45Var == null) {
                l45Var = null;
            }
            l45Var.e(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - j39Var.l;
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
            if (vu8.B(h39Var2)) {
                h39Var = h39Var2;
            } else {
                h39Var = null;
            }
            h39Var.e(f4, f2, i2, canvas2, rectF2);
            if (i3 < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        h39 h39Var = this.a;
        j39 j39Var = this.h;
        if (h39Var != null) {
            f5 = j39Var.m;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (j39Var.b != null && canvas.isHardwareAccelerated()) {
                j39Var.b.f(f, f2, f3, f4, canvas);
            } else {
                float f6 = j39Var.l;
                if (f6 > 0.0f) {
                    int p1 = p0c.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - j39Var.l;
            if (f7 > 0.0f) {
                j(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.f(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int g() {
        return k().g();
    }

    @Override
    public final int h() {
        return k().h();
    }

    @Override
    public final boolean i() {
        l45 l45Var = this.h.b;
        h39 h39Var = null;
        if (l45Var == null) {
            l45Var = null;
        }
        h39 h39Var2 = this.a;
        if (vu8.B(h39Var2)) {
            h39Var = h39Var2;
        }
        if (l45Var != null && l45Var.g() > 1) {
            if (h39Var2 == null || (h39Var != null && h39Var.i())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        j39 j39Var = this.h;
        boolean z = j39Var.k;
        Paint paint = this.b;
        if (z) {
            float f7 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f7);
            if (this.d == null || this.e != j39Var.j || this.f != max) {
                this.e = j39Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, p0c.p1(0.8f, j39Var.j), j39Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (255.0f * f5));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, xr1.y(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(p0c.p1(f5, j39Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final y45 k() {
        l45 l45Var = this.h.b;
        h39 h39Var = null;
        if (l45Var == null) {
            l45Var = null;
        }
        h39 h39Var2 = this.a;
        if (vu8.B(h39Var2)) {
            h39Var = h39Var2;
        }
        if (h39Var != null && l45Var.g() >= h39Var.g()) {
            return h39Var;
        }
        return l45Var;
    }

    @Override
    public final void c(qm0 qm0Var) {
    }
}
