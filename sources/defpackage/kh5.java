package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class kh5 extends View implements tie {
    public lg5 H;
    public lg5 I;
    public int J;
    public float K;
    public final lh5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final sd0 c;
    public final hm0 d;
    public final hm0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final lg5[] y;

    public kh5(lh5 lh5Var, Context context) {
        super(context);
        this.L = lh5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new sd0((wie) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new lg5[3];
        this.J = -1;
        this.K = 1.0f;
        hm0 hm0Var = new hm0(9);
        this.d = hm0Var;
        hm0 hm0Var2 = new hm0(12);
        this.e = hm0Var2;
        hm0Var.a = nm.M(76.0f);
        hm0Var.b = nm.M(92.0f);
        hm0Var.b();
        hm0Var2.a = nm.M(80.0f);
        hm0Var2.b = nm.M(95.0f);
        hm0Var2.b();
        paint.setColor(ro2.f(0.0f, aje.v0(null, aje.Yg, false), aje.v0(null, aje.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(ro2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        d1c d1cVar;
        ki5 ki5Var = this.L.q0;
        if (!ki5Var.k && ((d1cVar = ki5Var.h) == null || !d1cVar.muted || d1cVar.can_self_unmute)) {
            if (ki5Var.e) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        if (i == this.J) {
            return;
        }
        this.J = i;
        lg5[] lg5VarArr = this.y;
        if (lg5VarArr[i] == null) {
            lg5VarArr[i] = new lg5(i);
            int i2 = this.J;
            if (i2 == 2) {
                lg5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{aje.v0(null, aje.Rh, false), aje.v0(null, aje.Th, false), aje.v0(null, aje.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                lg5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{aje.v0(null, aje.oh, false), aje.v0(null, aje.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                lg5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{aje.v0(null, aje.sh, false), aje.v0(null, aje.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        lg5 lg5Var = lg5VarArr[this.J];
        lg5 lg5Var2 = this.H;
        if (lg5Var != lg5Var2) {
            this.I = lg5Var2;
            this.H = lg5Var;
            if (lg5Var2 != null && z) {
                this.K = 0.0f;
            } else {
                this.K = 1.0f;
                this.I = null;
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lg5 lg5Var;
        float f;
        lg5 lg5Var2;
        super.onDraw(canvas);
        RectF rectF = nm.P;
        hh5 hh5Var = this.L.a;
        rectF.set(hh5Var.getX() + hh5Var.S, hh5Var.getY() + hh5Var.R, (hh5Var.getX() + hh5Var.getMeasuredWidth()) - hh5Var.S, hh5Var.getY() + hh5Var.getMeasuredHeight() + hh5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, f3, width, height);
        imageReceiver.o0((int) hh5Var.b);
        imageReceiver.g(canvas);
        float f4 = hh5Var.b;
        canvas.drawRoundRect(rectF, f4, f4, this.h);
        float f5 = this.r;
        float f6 = this.n;
        if (f5 != f6) {
            float f7 = this.s;
            float f8 = (16.0f * f7) + f6;
            this.n = f8;
            if (f7 > 0.0f) {
                if (f8 > f5) {
                    this.n = f5;
                }
                f5 = f8;
            } else {
                if (f8 < f5) {
                    this.n = f5;
                }
                f5 = f8;
            }
        } else {
            f5 = f6;
        }
        float f9 = this.K;
        if (f9 != 1.0f) {
            if (this.I != null) {
                f9 += 0.07272727f;
                this.K = f9;
            }
            if (f9 >= 1.0f) {
                this.K = 1.0f;
                this.I = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        lg5 lg5Var3 = this.H;
        if (lg5Var3 != null) {
            lg5Var3.b((int) (this.x - nm.M(100.0f)), (int) (this.w - nm.M(100.0f)), nm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        hm0 hm0Var = this.e;
        hm0Var.e(f11, 1.0f);
        float f12 = this.n;
        hm0 hm0Var2 = this.d;
        hm0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (lg5Var2 = this.I) != null) {
                paint.setShader(lg5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (lg5Var = this.H) != null) {
                    paint.setShader(lg5Var.g);
                    f = this.K;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            hm0Var.a(this.w, this.x, canvas, paint);
            hm0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.g(canvas);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        float M = nm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (mg5.t5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0((int) f2);
        imageReceiver.g0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(ro2.f(0.0f, aje.v0(null, aje.Yg, false), aje.v0(null, aje.Zg, false)));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
