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
public final class tm5 extends View implements w6c {
    public tl5 H;
    public tl5 I;
    public int J;
    public float K;
    public final um5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final le0 c;
    public final gn0 d;
    public final gn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final tl5[] y;

    public tm5(um5 um5Var, Context context) {
        super(context);
        this.L = um5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new le0((z6c) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new tl5[3];
        this.J = -1;
        this.K = 1.0f;
        gn0 gn0Var = new gn0(9);
        this.d = gn0Var;
        gn0 gn0Var2 = new gn0(12);
        this.e = gn0Var2;
        gn0Var.a = cn.M(76.0f);
        gn0Var.b = cn.M(92.0f);
        gn0Var.b();
        gn0Var2.a = cn.M(80.0f);
        gn0Var2.b = cn.M(95.0f);
        gn0Var2.b();
        paint.setColor(mr2.f(0.0f, d7c.v0(null, d7c.Yg, false), d7c.v0(null, d7c.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(mr2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ao5 ao5Var = this.L.q0;
        if (!ao5Var.k && ((groupCallParticipant = ao5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (ao5Var.e) {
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
        tl5[] tl5VarArr = this.y;
        if (tl5VarArr[i] == null) {
            tl5VarArr[i] = new tl5(i);
            int i2 = this.J;
            if (i2 == 2) {
                tl5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{d7c.v0(null, d7c.Rh, false), d7c.v0(null, d7c.Th, false), d7c.v0(null, d7c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                tl5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{d7c.v0(null, d7c.oh, false), d7c.v0(null, d7c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                tl5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{d7c.v0(null, d7c.sh, false), d7c.v0(null, d7c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        tl5 tl5Var = tl5VarArr[this.J];
        tl5 tl5Var2 = this.H;
        if (tl5Var != tl5Var2) {
            this.I = tl5Var2;
            this.H = tl5Var;
            if (tl5Var2 != null && z) {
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
        tl5 tl5Var;
        float f;
        tl5 tl5Var2;
        super.onDraw(canvas);
        RectF rectF = cn.P;
        qm5 qm5Var = this.L.a;
        rectF.set(qm5Var.getX() + qm5Var.S, qm5Var.getY() + qm5Var.R, (qm5Var.getX() + qm5Var.getMeasuredWidth()) - qm5Var.S, qm5Var.getY() + qm5Var.getMeasuredHeight() + qm5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, f3, width, height);
        imageReceiver.p0((int) qm5Var.b);
        imageReceiver.g(canvas);
        float f4 = qm5Var.b;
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
        tl5 tl5Var3 = this.H;
        if (tl5Var3 != null) {
            tl5Var3.b((int) (this.x - cn.M(100.0f)), (int) (this.w - cn.M(100.0f)), cn.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        gn0 gn0Var = this.e;
        gn0Var.e(f11, 1.0f);
        float f12 = this.n;
        gn0 gn0Var2 = this.d;
        gn0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (tl5Var2 = this.I) != null) {
                paint.setShader(tl5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (tl5Var = this.H) != null) {
                    paint.setShader(tl5Var.g);
                    f = this.K;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            gn0Var.a(this.w, this.x, canvas, paint);
            gn0Var2.a(this.w, this.x, canvas, paint);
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
        float M = cn.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (ul5.t5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.p0((int) f2);
        imageReceiver.h0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(mr2.f(0.0f, d7c.v0(null, d7c.Yg, false), d7c.v0(null, d7c.Zg, false)));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
