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
public final class ee5 extends View implements ptb {
    public dd5 E;
    public dd5 F;
    public int G;
    public float H;
    public final fe5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final oc0 c;
    public final dl0 d;
    public final dl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final dd5[] y;

    public ee5(fe5 fe5Var, Context context) {
        super(context);
        this.I = fe5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new oc0((stb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new dd5[3];
        this.G = -1;
        this.H = 1.0f;
        dl0 dl0Var = new dl0(9);
        this.d = dl0Var;
        dl0 dl0Var2 = new dl0(12);
        this.e = dl0Var2;
        dl0Var.a = ol.M(76.0f);
        dl0Var.b = ol.M(92.0f);
        dl0Var.b();
        dl0Var2.a = ol.M(80.0f);
        dl0Var2.b = ol.M(95.0f);
        dl0Var2.b();
        paint.setColor(lo2.f(0.0f, xtb.w0(null, xtb.gh, false), xtb.w0(null, xtb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(lo2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        mf5 mf5Var = this.I.n0;
        if (!mf5Var.k && ((groupCallParticipant = mf5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (mf5Var.e) {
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
        dd5[] dd5VarArr = this.y;
        if (dd5VarArr[i] == null) {
            dd5VarArr[i] = new dd5(i);
            int i2 = this.G;
            if (i2 == 2) {
                dd5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{xtb.w0(null, xtb.Zh, false), xtb.w0(null, xtb.bi, false), xtb.w0(null, xtb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                dd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xtb.w0(null, xtb.wh, false), xtb.w0(null, xtb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                dd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xtb.w0(null, xtb.Ah, false), xtb.w0(null, xtb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        dd5 dd5Var = dd5VarArr[this.G];
        dd5 dd5Var2 = this.E;
        if (dd5Var != dd5Var2) {
            this.F = dd5Var2;
            this.E = dd5Var;
            if (dd5Var2 != null && z) {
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
        dd5 dd5Var;
        float f;
        dd5 dd5Var2;
        super.onDraw(canvas);
        RectF rectF = ol.P;
        be5 be5Var = this.I.a;
        rectF.set(be5Var.getX() + be5Var.P, be5Var.getY() + be5Var.O, (be5Var.getX() + be5Var.getMeasuredWidth()) - be5Var.P, be5Var.getY() + be5Var.getMeasuredHeight() + be5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) be5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = be5Var.b;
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
        dd5 dd5Var3 = this.E;
        if (dd5Var3 != null) {
            dd5Var3.b((int) (this.x - ol.M(100.0f)), (int) (this.w - ol.M(100.0f)), ol.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        dl0 dl0Var = this.e;
        dl0Var.e(f11, 1.0f);
        float f12 = this.n;
        dl0 dl0Var2 = this.d;
        dl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (dd5Var2 = this.F) != null) {
                paint.setShader(dd5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (dd5Var = this.E) != null) {
                    paint.setShader(dd5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            dl0Var.a(this.w, this.x, canvas, paint);
            dl0Var2.a(this.w, this.x, canvas, paint);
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
        float M = ol.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (ed5.q5) {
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
            this.f.setColor(lo2.f(0.0f, xtb.w0(null, xtb.gh, false), xtb.w0(null, xtb.hh, false)));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
