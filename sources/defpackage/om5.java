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
public final class om5 extends View implements hrd {
    public ol5 H;
    public ol5 I;
    public int J;
    public float K;
    public final pm5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final je0 c;
    public final dn0 d;
    public final dn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ol5[] y;

    public om5(pm5 pm5Var, Context context) {
        super(context);
        this.L = pm5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new je0((krd) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ol5[3];
        this.J = -1;
        this.K = 1.0f;
        dn0 dn0Var = new dn0(9);
        this.d = dn0Var;
        dn0 dn0Var2 = new dn0(12);
        this.e = dn0Var2;
        dn0Var.a = an.M(76.0f);
        dn0Var.b = an.M(92.0f);
        dn0Var.b();
        dn0Var2.a = an.M(80.0f);
        dn0Var2.b = an.M(95.0f);
        dn0Var2.b();
        paint.setColor(gr2.f(0.0f, ord.v0(null, ord.Yg, false), ord.v0(null, ord.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(gr2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        vn5 vn5Var = this.L.q0;
        if (!vn5Var.k && ((groupCallParticipant = vn5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (vn5Var.e) {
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
        ol5[] ol5VarArr = this.y;
        if (ol5VarArr[i] == null) {
            ol5VarArr[i] = new ol5(i);
            int i2 = this.J;
            if (i2 == 2) {
                ol5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{ord.v0(null, ord.Rh, false), ord.v0(null, ord.Th, false), ord.v0(null, ord.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ol5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ord.v0(null, ord.oh, false), ord.v0(null, ord.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ol5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ord.v0(null, ord.sh, false), ord.v0(null, ord.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ol5 ol5Var = ol5VarArr[this.J];
        ol5 ol5Var2 = this.H;
        if (ol5Var != ol5Var2) {
            this.I = ol5Var2;
            this.H = ol5Var;
            if (ol5Var2 != null && z) {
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
        ol5 ol5Var;
        float f;
        ol5 ol5Var2;
        super.onDraw(canvas);
        RectF rectF = an.P;
        lm5 lm5Var = this.L.a;
        rectF.set(lm5Var.getX() + lm5Var.S, lm5Var.getY() + lm5Var.R, (lm5Var.getX() + lm5Var.getMeasuredWidth()) - lm5Var.S, lm5Var.getY() + lm5Var.getMeasuredHeight() + lm5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, f3, width, height);
        imageReceiver.p0((int) lm5Var.b);
        imageReceiver.g(canvas);
        float f4 = lm5Var.b;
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
        ol5 ol5Var3 = this.H;
        if (ol5Var3 != null) {
            ol5Var3.b((int) (this.x - an.M(100.0f)), (int) (this.w - an.M(100.0f)), an.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        dn0 dn0Var = this.e;
        dn0Var.e(f11, 1.0f);
        float f12 = this.n;
        dn0 dn0Var2 = this.d;
        dn0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (ol5Var2 = this.I) != null) {
                paint.setShader(ol5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (ol5Var = this.H) != null) {
                    paint.setShader(ol5Var.g);
                    f = this.K;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            dn0Var.a(this.w, this.x, canvas, paint);
            dn0Var2.a(this.w, this.x, canvas, paint);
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
        float M = an.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (pl5.t5) {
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
            this.f.setColor(gr2.f(0.0f, ord.v0(null, ord.Yg, false), ord.v0(null, ord.Zg, false)));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
