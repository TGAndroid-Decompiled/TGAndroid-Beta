package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
public final class qx8 implements b45, dn0, k35 {
    public final px8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final rx8 h;

    public qx8(rx8 rx8Var, px8 px8Var) {
        this.h = rx8Var;
        this.a = px8Var;
    }

    @Override
    public final int a() {
        return k().a();
    }

    @Override
    public final cn0 b() {
        return new cn0(this, this, this);
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        float f4;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        px8 px8Var;
        rx8 rx8Var = this.h;
        px8 px8Var2 = this.a;
        if (px8Var2 != null) {
            f3 = rx8Var.m;
        } else {
            f3 = 0.0f;
        }
        int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
        if (i3 < 0) {
            x25 x25Var = rx8Var.b;
            if (x25Var == null) {
                x25Var = null;
            }
            x25Var.e(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - rx8Var.l;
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
            if (qp8.B(px8Var2)) {
                px8Var = px8Var2;
            } else {
                px8Var = null;
            }
            px8Var.e(f4, f2, i2, canvas2, rectF2);
            if (i3 < 0) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        px8 px8Var = this.a;
        rx8 rx8Var = this.h;
        if (px8Var != null) {
            f5 = rx8Var.m;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            if (rx8Var.b != null && canvas.isHardwareAccelerated()) {
                rx8Var.b.f(f, f2, f3, f4, canvas);
            } else {
                float f6 = rx8Var.l;
                if (f6 > 0.0f) {
                    int q1 = ave.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            }
            float f7 = 1.0f - rx8Var.l;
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
        x25 x25Var = this.h.b;
        px8 px8Var = null;
        if (x25Var == null) {
            x25Var = null;
        }
        px8 px8Var2 = this.a;
        if (qp8.B(px8Var2)) {
            px8Var = px8Var2;
        }
        if (x25Var != null && x25Var.g() > 1) {
            if (px8Var2 == null || (px8Var != null && px8Var.i())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        rx8 rx8Var = this.h;
        boolean z = rx8Var.k;
        Paint paint = this.b;
        if (z) {
            float f7 = f3 - f;
            float max = Math.max(1.0f, 0.65f * f7);
            if (this.d == null || this.e != rx8Var.j || this.f != max) {
                this.e = rx8Var.j;
                this.f = max;
                this.d = new RadialGradient(0.0f, 0.0f, max, ave.q1(0.8f, rx8Var.j), rx8Var.j, Shader.TileMode.CLAMP);
            }
            canvas.save();
            canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
            paint.setShader(this.d);
            paint.setColor(-16777216);
            paint.setAlpha((int) (255.0f * f5));
            canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, vp1.x(f4, f2, 2.0f, f6), paint);
            canvas.restore();
            return;
        }
        paint.setShader(null);
        paint.setColor(ave.q1(f5, rx8Var.j));
        canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
    }

    public final k35 k() {
        x25 x25Var = this.h.b;
        px8 px8Var = null;
        if (x25Var == null) {
            x25Var = null;
        }
        px8 px8Var2 = this.a;
        if (qp8.B(px8Var2)) {
            px8Var = px8Var2;
        }
        if (px8Var != null && x25Var.g() >= px8Var.g()) {
            return px8Var;
        }
        return x25Var;
    }

    @Override
    public final void c(cn0 cn0Var) {
    }
}
