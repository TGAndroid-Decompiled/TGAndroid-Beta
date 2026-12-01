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
import org.telegram.tgnet.TLRPC;
public final class jd5 extends View implements ssb {
    public ic5 E;
    public ic5 F;
    public int G;
    public float H;
    public final kd5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final bc0 c;
    public final rk0 d;
    public final rk0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ic5[] y;

    public jd5(kd5 kd5Var, Context context) {
        super(context);
        this.I = kd5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new bc0((vsb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ic5[3];
        this.G = -1;
        this.H = 1.0f;
        rk0 rk0Var = new rk0(9);
        this.d = rk0Var;
        rk0 rk0Var2 = new rk0(12);
        this.e = rk0Var2;
        rk0Var.a = gl.M(76.0f);
        rk0Var.b = gl.M(92.0f);
        rk0Var.b();
        rk0Var2.a = gl.M(80.0f);
        rk0Var2.b = gl.M(95.0f);
        rk0Var2.b();
        paint.setColor(yn2.f(0.0f, zsb.w0(null, zsb.gh, false), zsb.w0(null, zsb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(yn2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        re5 re5Var = this.I.n0;
        if (!re5Var.k && ((groupCallParticipant = re5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (re5Var.e) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        if (i == this.G) {
            return;
        }
        this.G = i;
        ic5[] ic5VarArr = this.y;
        if (ic5VarArr[i] == null) {
            ic5VarArr[i] = new ic5(i);
            int i2 = this.G;
            if (i2 == 2) {
                ic5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{zsb.w0(null, zsb.Zh, false), zsb.w0(null, zsb.bi, false), zsb.w0(null, zsb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ic5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{zsb.w0(null, zsb.wh, false), zsb.w0(null, zsb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ic5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{zsb.w0(null, zsb.Ah, false), zsb.w0(null, zsb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ic5 ic5Var = ic5VarArr[this.G];
        ic5 ic5Var2 = this.E;
        if (ic5Var != ic5Var2) {
            this.F = ic5Var2;
            this.E = ic5Var;
            if (ic5Var2 != null && z) {
                this.H = 0.0f;
            } else {
                this.H = 1.0f;
                this.F = null;
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ic5 ic5Var;
        float f;
        ic5 ic5Var2;
        super.onDraw(canvas);
        RectF rectF = gl.P;
        gd5 gd5Var = this.I.a;
        rectF.set(gd5Var.getX() + gd5Var.P, gd5Var.getY() + gd5Var.O, (gd5Var.getX() + gd5Var.getMeasuredWidth()) - gd5Var.P, gd5Var.getY() + gd5Var.getMeasuredHeight() + gd5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) gd5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = gd5Var.b;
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
        float f9 = this.H;
        if (f9 != 1.0f) {
            if (this.F != null) {
                f9 += 0.07272727f;
                this.H = f9;
            }
            if (f9 >= 1.0f) {
                this.H = 1.0f;
                this.F = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        ic5 ic5Var3 = this.E;
        if (ic5Var3 != null) {
            ic5Var3.b((int) (this.x - gl.M(100.0f)), (int) (this.w - gl.M(100.0f)), gl.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        rk0 rk0Var = this.e;
        rk0Var.e(f11, 1.0f);
        float f12 = this.n;
        rk0 rk0Var2 = this.d;
        rk0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (ic5Var2 = this.F) != null) {
                paint.setShader(ic5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (ic5Var = this.E) != null) {
                    paint.setShader(ic5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            rk0Var.a(this.w, this.x, canvas, paint);
            rk0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.h(canvas, null);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        float M = gl.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (jc5.q5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.q0((int) f2);
        imageReceiver.i0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(yn2.f(0.0f, zsb.w0(null, zsb.gh, false), zsb.w0(null, zsb.hh, false)));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
