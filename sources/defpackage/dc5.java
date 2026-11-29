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
public final class dc5 extends View implements tqb {
    public cb5 E;
    public cb5 F;
    public int G;
    public float H;
    public final ec5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final rc0 c;
    public final gl0 d;
    public final gl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final cb5[] y;

    public dc5(ec5 ec5Var, Context context) {
        super(context);
        this.I = ec5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new rc0((wqb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new cb5[3];
        this.G = -1;
        this.H = 1.0f;
        gl0 gl0Var = new gl0(9);
        this.d = gl0Var;
        gl0 gl0Var2 = new gl0(12);
        this.e = gl0Var2;
        gl0Var.a = hm.L(76.0f);
        gl0Var.b = hm.L(92.0f);
        gl0Var.b();
        gl0Var2.a = hm.L(80.0f);
        gl0Var2.b = hm.L(95.0f);
        gl0Var2.b();
        paint.setColor(co2.f(0.0f, brb.w0(null, brb.gh, false), brb.w0(null, brb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(co2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ld5 ld5Var = this.I.n0;
        if (!ld5Var.k && ((groupCallParticipant = ld5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (ld5Var.e) {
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
        cb5[] cb5VarArr = this.y;
        if (cb5VarArr[i] == null) {
            cb5VarArr[i] = new cb5(i);
            int i2 = this.G;
            if (i2 == 2) {
                cb5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{brb.w0(null, brb.Zh, false), brb.w0(null, brb.bi, false), brb.w0(null, brb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                cb5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{brb.w0(null, brb.wh, false), brb.w0(null, brb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                cb5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{brb.w0(null, brb.Ah, false), brb.w0(null, brb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        cb5 cb5Var = cb5VarArr[this.G];
        cb5 cb5Var2 = this.E;
        if (cb5Var != cb5Var2) {
            this.F = cb5Var2;
            this.E = cb5Var;
            if (cb5Var2 != null && z) {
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
        cb5 cb5Var;
        float f;
        cb5 cb5Var2;
        super.onDraw(canvas);
        RectF rectF = hm.P;
        ac5 ac5Var = this.I.a;
        rectF.set(ac5Var.getX() + ac5Var.P, ac5Var.getY() + ac5Var.O, (ac5Var.getX() + ac5Var.getMeasuredWidth()) - ac5Var.P, ac5Var.getY() + ac5Var.getMeasuredHeight() + ac5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) ac5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = ac5Var.b;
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
        cb5 cb5Var3 = this.E;
        if (cb5Var3 != null) {
            cb5Var3.b((int) (this.x - hm.L(100.0f)), (int) (this.w - hm.L(100.0f)), hm.L(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        gl0 gl0Var = this.e;
        gl0Var.e(f11, 1.0f);
        float f12 = this.n;
        gl0 gl0Var2 = this.d;
        gl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (cb5Var2 = this.F) != null) {
                paint.setShader(cb5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (cb5Var = this.E) != null) {
                    paint.setShader(cb5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            gl0Var.a(this.w, this.x, canvas, paint);
            gl0Var2.a(this.w, this.x, canvas, paint);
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
        float L = hm.L(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (db5.u5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = L / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.q0((int) f2);
        imageReceiver.i0(this.w - f2, this.x - f2, L, L);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(co2.f(0.0f, brb.w0(null, brb.gh, false), brb.w0(null, brb.hh, false)));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
