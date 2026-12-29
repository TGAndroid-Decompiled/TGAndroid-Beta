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
public final class mh5 extends View implements rle {
    public ng5 H;
    public ng5 I;
    public int J;
    public float K;
    public final nh5 L;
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
    public final ng5[] y;

    public mh5(nh5 nh5Var, Context context) {
        super(context);
        this.L = nh5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new sd0((ule) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ng5[3];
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
        paint.setColor(so2.f(0.0f, yle.v0(null, yle.Yg, false), yle.v0(null, yle.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(so2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        u3c u3cVar;
        mi5 mi5Var = this.L.q0;
        if (!mi5Var.k && ((u3cVar = mi5Var.h) == null || !u3cVar.muted || u3cVar.can_self_unmute)) {
            if (mi5Var.e) {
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
        ng5[] ng5VarArr = this.y;
        if (ng5VarArr[i] == null) {
            ng5VarArr[i] = new ng5(i);
            int i2 = this.J;
            if (i2 == 2) {
                ng5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{yle.v0(null, yle.Rh, false), yle.v0(null, yle.Th, false), yle.v0(null, yle.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ng5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{yle.v0(null, yle.oh, false), yle.v0(null, yle.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ng5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{yle.v0(null, yle.sh, false), yle.v0(null, yle.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ng5 ng5Var = ng5VarArr[this.J];
        ng5 ng5Var2 = this.H;
        if (ng5Var != ng5Var2) {
            this.I = ng5Var2;
            this.H = ng5Var;
            if (ng5Var2 != null && z) {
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
        ng5 ng5Var;
        float f;
        ng5 ng5Var2;
        super.onDraw(canvas);
        RectF rectF = nm.P;
        jh5 jh5Var = this.L.a;
        rectF.set(jh5Var.getX() + jh5Var.S, jh5Var.getY() + jh5Var.R, (jh5Var.getX() + jh5Var.getMeasuredWidth()) - jh5Var.S, jh5Var.getY() + jh5Var.getMeasuredHeight() + jh5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, f3, width, height);
        imageReceiver.o0((int) jh5Var.b);
        imageReceiver.g(canvas);
        float f4 = jh5Var.b;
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
        ng5 ng5Var3 = this.H;
        if (ng5Var3 != null) {
            ng5Var3.b((int) (this.x - nm.M(100.0f)), (int) (this.w - nm.M(100.0f)), nm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        hm0 hm0Var = this.e;
        hm0Var.e(f11, 1.0f);
        float f12 = this.n;
        hm0 hm0Var2 = this.d;
        hm0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (ng5Var2 = this.I) != null) {
                paint.setShader(ng5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (ng5Var = this.H) != null) {
                    paint.setShader(ng5Var.g);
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
        if (og5.t5) {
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
            this.f.setColor(so2.f(0.0f, yle.v0(null, yle.Yg, false), yle.v0(null, yle.Zg, false)));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
