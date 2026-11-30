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
public final class lc5 extends View implements qrb {
    public kb5 E;
    public kb5 F;
    public int G;
    public float H;
    public final mc5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final rb0 c;
    public final gk0 d;
    public final gk0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final kb5[] y;

    public lc5(mc5 mc5Var, Context context) {
        super(context);
        this.I = mc5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new rb0((trb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new kb5[3];
        this.G = -1;
        this.H = 1.0f;
        gk0 gk0Var = new gk0(9);
        this.d = gk0Var;
        gk0 gk0Var2 = new gk0(12);
        this.e = gk0Var2;
        gk0Var.a = hl.M(76.0f);
        gk0Var.b = hl.M(92.0f);
        gk0Var.b();
        gk0Var2.a = hl.M(80.0f);
        gk0Var2.b = hl.M(95.0f);
        gk0Var2.b();
        paint.setColor(fn2.f(0.0f, xrb.w0(null, xrb.gh, false), xrb.w0(null, xrb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(fn2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        td5 td5Var = this.I.n0;
        if (!td5Var.k && ((groupCallParticipant = td5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (td5Var.e) {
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
        kb5[] kb5VarArr = this.y;
        if (kb5VarArr[i] == null) {
            kb5VarArr[i] = new kb5(i);
            int i2 = this.G;
            if (i2 == 2) {
                kb5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{xrb.w0(null, xrb.Zh, false), xrb.w0(null, xrb.bi, false), xrb.w0(null, xrb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                kb5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xrb.w0(null, xrb.wh, false), xrb.w0(null, xrb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                kb5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xrb.w0(null, xrb.Ah, false), xrb.w0(null, xrb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        kb5 kb5Var = kb5VarArr[this.G];
        kb5 kb5Var2 = this.E;
        if (kb5Var != kb5Var2) {
            this.F = kb5Var2;
            this.E = kb5Var;
            if (kb5Var2 != null && z) {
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
        kb5 kb5Var;
        float f;
        kb5 kb5Var2;
        super.onDraw(canvas);
        RectF rectF = hl.P;
        ic5 ic5Var = this.I.a;
        rectF.set(ic5Var.getX() + ic5Var.P, ic5Var.getY() + ic5Var.O, (ic5Var.getX() + ic5Var.getMeasuredWidth()) - ic5Var.P, ic5Var.getY() + ic5Var.getMeasuredHeight() + ic5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) ic5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = ic5Var.b;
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
        kb5 kb5Var3 = this.E;
        if (kb5Var3 != null) {
            kb5Var3.b((int) (this.x - hl.M(100.0f)), (int) (this.w - hl.M(100.0f)), hl.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        gk0 gk0Var = this.e;
        gk0Var.e(f11, 1.0f);
        float f12 = this.n;
        gk0 gk0Var2 = this.d;
        gk0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (kb5Var2 = this.F) != null) {
                paint.setShader(kb5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (kb5Var = this.E) != null) {
                    paint.setShader(kb5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            gk0Var.a(this.w, this.x, canvas, paint);
            gk0Var2.a(this.w, this.x, canvas, paint);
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
        float M = hl.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (lb5.u5) {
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
            this.f.setColor(fn2.f(0.0f, xrb.w0(null, xrb.gh, false), xrb.w0(null, xrb.hh, false)));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
