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
public final class pe5 extends View implements tue {
    public qd5 H;
    public qd5 I;
    public int J;
    public float K;
    public final qe5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final nd0 c;
    public final bm0 d;
    public final bm0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final qd5[] y;

    public pe5(qe5 qe5Var, Context context) {
        super(context);
        this.L = qe5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new nd0((wue) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new qd5[3];
        this.J = -1;
        this.K = 1.0f;
        bm0 bm0Var = new bm0(9);
        this.d = bm0Var;
        bm0 bm0Var2 = new bm0(12);
        this.e = bm0Var2;
        bm0Var.a = pm.M(76.0f);
        bm0Var.b = pm.M(92.0f);
        bm0Var.b();
        bm0Var2.a = pm.M(80.0f);
        bm0Var2.b = pm.M(95.0f);
        bm0Var2.b();
        paint.setColor(en2.f(0.0f, ave.v0(null, ave.Yg, false), ave.v0(null, ave.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(en2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        xyb xybVar;
        nf5 nf5Var = this.L.q0;
        if (!nf5Var.k && ((xybVar = nf5Var.h) == null || !xybVar.muted || xybVar.can_self_unmute)) {
            if (nf5Var.e) {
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
        qd5[] qd5VarArr = this.y;
        if (qd5VarArr[i] == null) {
            qd5VarArr[i] = new qd5(i);
            int i2 = this.J;
            if (i2 == 2) {
                qd5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{ave.v0(null, ave.Rh, false), ave.v0(null, ave.Th, false), ave.v0(null, ave.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                qd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ave.v0(null, ave.oh, false), ave.v0(null, ave.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                qd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ave.v0(null, ave.sh, false), ave.v0(null, ave.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        qd5 qd5Var = qd5VarArr[this.J];
        qd5 qd5Var2 = this.H;
        if (qd5Var != qd5Var2) {
            this.I = qd5Var2;
            this.H = qd5Var;
            if (qd5Var2 != null && z) {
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
        qd5 qd5Var;
        float f;
        qd5 qd5Var2;
        super.onDraw(canvas);
        RectF rectF = pm.P;
        me5 me5Var = this.L.a;
        rectF.set(me5Var.getX() + me5Var.S, me5Var.getY() + me5Var.R, (me5Var.getX() + me5Var.getMeasuredWidth()) - me5Var.S, me5Var.getY() + me5Var.getMeasuredHeight() + me5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, f3, width, height);
        imageReceiver.o0((int) me5Var.b);
        imageReceiver.g(canvas);
        float f4 = me5Var.b;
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
        qd5 qd5Var3 = this.H;
        if (qd5Var3 != null) {
            qd5Var3.b((int) (this.x - pm.M(100.0f)), (int) (this.w - pm.M(100.0f)), pm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        bm0 bm0Var = this.e;
        bm0Var.e(f11, 1.0f);
        float f12 = this.n;
        bm0 bm0Var2 = this.d;
        bm0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (qd5Var2 = this.I) != null) {
                paint.setShader(qd5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (qd5Var = this.H) != null) {
                    paint.setShader(qd5Var.g);
                    f = this.K;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            bm0Var.a(this.w, this.x, canvas, paint);
            bm0Var2.a(this.w, this.x, canvas, paint);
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
        float M = pm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (rd5.t5) {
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
            this.f.setColor(en2.f(0.0f, ave.v0(null, ave.Yg, false), ave.v0(null, ave.Zg, false)));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
