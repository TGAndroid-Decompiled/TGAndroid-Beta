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
public final class gb5 extends View implements hqb {
    public ga5 E;
    public ga5 F;
    public int G;
    public float H;
    public final hb5 I;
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
    public final ga5[] y;

    public gb5(hb5 hb5Var, Context context) {
        super(context);
        this.I = hb5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new rb0((kqb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ga5[3];
        this.G = -1;
        this.H = 1.0f;
        gk0 gk0Var = new gk0(9);
        this.d = gk0Var;
        gk0 gk0Var2 = new gk0(12);
        this.e = gk0Var2;
        gk0Var.a = gl.M(76.0f);
        gk0Var.b = gl.M(92.0f);
        gk0Var.b();
        gk0Var2.a = gl.M(80.0f);
        gk0Var2.b = gl.M(95.0f);
        gk0Var2.b();
        paint.setColor(en2.f(0.0f, pqb.w0(null, pqb.gh, false), pqb.w0(null, pqb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(en2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        pc5 pc5Var = this.I.n0;
        if (!pc5Var.k && ((groupCallParticipant = pc5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (pc5Var.e) {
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
        ga5[] ga5VarArr = this.y;
        if (ga5VarArr[i] == null) {
            ga5VarArr[i] = new ga5(i);
            int i2 = this.G;
            if (i2 == 2) {
                ga5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{pqb.w0(null, pqb.Zh, false), pqb.w0(null, pqb.bi, false), pqb.w0(null, pqb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ga5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{pqb.w0(null, pqb.wh, false), pqb.w0(null, pqb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ga5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{pqb.w0(null, pqb.Ah, false), pqb.w0(null, pqb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ga5 ga5Var = ga5VarArr[this.G];
        ga5 ga5Var2 = this.E;
        if (ga5Var != ga5Var2) {
            this.F = ga5Var2;
            this.E = ga5Var;
            if (ga5Var2 != null && z) {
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
        ga5 ga5Var;
        float f;
        ga5 ga5Var2;
        super.onDraw(canvas);
        RectF rectF = gl.P;
        db5 db5Var = this.I.a;
        rectF.set(db5Var.getX() + db5Var.P, db5Var.getY() + db5Var.O, (db5Var.getX() + db5Var.getMeasuredWidth()) - db5Var.P, db5Var.getY() + db5Var.getMeasuredHeight() + db5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) db5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = db5Var.b;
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
        ga5 ga5Var3 = this.E;
        if (ga5Var3 != null) {
            ga5Var3.b((int) (this.x - gl.M(100.0f)), (int) (this.w - gl.M(100.0f)), gl.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        gk0 gk0Var = this.e;
        gk0Var.e(f11, 1.0f);
        float f12 = this.n;
        gk0 gk0Var2 = this.d;
        gk0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (ga5Var2 = this.F) != null) {
                paint.setShader(ga5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (ga5Var = this.E) != null) {
                    paint.setShader(ga5Var.g);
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
        float M = gl.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (ha5.u5) {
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
            this.f.setColor(en2.f(0.0f, pqb.w0(null, pqb.gh, false), pqb.w0(null, pqb.hh, false)));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
