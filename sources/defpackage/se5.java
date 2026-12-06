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
public final class se5 extends View implements kvb {
    public sd5 E;
    public sd5 F;
    public int G;
    public float H;
    public final te5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final uc0 c;
    public final kl0 d;
    public final kl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final sd5[] y;

    public se5(te5 te5Var, Context context) {
        super(context);
        this.I = te5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new uc0((nvb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new sd5[3];
        this.G = -1;
        this.H = 1.0f;
        kl0 kl0Var = new kl0(9);
        this.d = kl0Var;
        kl0 kl0Var2 = new kl0(12);
        this.e = kl0Var2;
        kl0Var.a = ul.M(76.0f);
        kl0Var.b = ul.M(92.0f);
        kl0Var.b();
        kl0Var2.a = ul.M(80.0f);
        kl0Var2.b = ul.M(95.0f);
        kl0Var2.b();
        paint.setColor(qo2.f(0.0f, svb.x0(null, svb.eh, false), svb.x0(null, svb.fh, false)));
        paint.setAlpha(102);
        paint2.setColor(qo2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ag5 ag5Var = this.I.n0;
        if (!ag5Var.k && ((groupCallParticipant = ag5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (ag5Var.e) {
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
        sd5[] sd5VarArr = this.y;
        if (sd5VarArr[i] == null) {
            sd5VarArr[i] = new sd5(i);
            int i2 = this.G;
            if (i2 == 2) {
                sd5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{svb.x0(null, svb.Xh, false), svb.x0(null, svb.Zh, false), svb.x0(null, svb.Yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                sd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{svb.x0(null, svb.uh, false), svb.x0(null, svb.wh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                sd5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{svb.x0(null, svb.yh, false), svb.x0(null, svb.xh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        sd5 sd5Var = sd5VarArr[this.G];
        sd5 sd5Var2 = this.E;
        if (sd5Var != sd5Var2) {
            this.F = sd5Var2;
            this.E = sd5Var;
            if (sd5Var2 != null && z) {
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
        sd5 sd5Var;
        float f;
        sd5 sd5Var2;
        super.onDraw(canvas);
        RectF rectF = ul.P;
        pe5 pe5Var = this.I.a;
        rectF.set(pe5Var.getX() + pe5Var.P, pe5Var.getY() + pe5Var.O, (pe5Var.getX() + pe5Var.getMeasuredWidth()) - pe5Var.P, pe5Var.getY() + pe5Var.getMeasuredHeight() + pe5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) pe5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = pe5Var.b;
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
        sd5 sd5Var3 = this.E;
        if (sd5Var3 != null) {
            sd5Var3.b((int) (this.x - ul.M(100.0f)), (int) (this.w - ul.M(100.0f)), ul.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        kl0 kl0Var = this.e;
        kl0Var.e(f11, 1.0f);
        float f12 = this.n;
        kl0 kl0Var2 = this.d;
        kl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (sd5Var2 = this.F) != null) {
                paint.setShader(sd5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (sd5Var = this.E) != null) {
                    paint.setShader(sd5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            kl0Var.a(this.w, this.x, canvas, paint);
            kl0Var2.a(this.w, this.x, canvas, paint);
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
        float M = ul.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (td5.q5) {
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
            this.f.setColor(qo2.f(0.0f, svb.x0(null, svb.eh, false), svb.x0(null, svb.fh, false)));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
