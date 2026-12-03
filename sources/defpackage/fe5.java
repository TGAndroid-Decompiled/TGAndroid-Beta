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
public final class fe5 extends View implements ptb {
    public ed5 E;
    public ed5 F;
    public int G;
    public float H;
    public final ge5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final pc0 c;
    public final el0 d;
    public final el0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ed5[] y;

    public fe5(ge5 ge5Var, Context context) {
        super(context);
        this.I = ge5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new pc0((stb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ed5[3];
        this.G = -1;
        this.H = 1.0f;
        el0 el0Var = new el0(9);
        this.d = el0Var;
        el0 el0Var2 = new el0(12);
        this.e = el0Var2;
        el0Var.a = pl.M(76.0f);
        el0Var.b = pl.M(92.0f);
        el0Var.b();
        el0Var2.a = pl.M(80.0f);
        el0Var2.b = pl.M(95.0f);
        el0Var2.b();
        paint.setColor(mo2.f(0.0f, wtb.w0(null, wtb.gh, false), wtb.w0(null, wtb.hh, false)));
        paint.setAlpha(102);
        paint2.setColor(mo2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        nf5 nf5Var = this.I.n0;
        if (!nf5Var.k && ((groupCallParticipant = nf5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (nf5Var.e) {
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
        ed5[] ed5VarArr = this.y;
        if (ed5VarArr[i] == null) {
            ed5VarArr[i] = new ed5(i);
            int i2 = this.G;
            if (i2 == 2) {
                ed5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{wtb.w0(null, wtb.Zh, false), wtb.w0(null, wtb.bi, false), wtb.w0(null, wtb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ed5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.wh, false), wtb.w0(null, wtb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ed5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{wtb.w0(null, wtb.Ah, false), wtb.w0(null, wtb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ed5 ed5Var = ed5VarArr[this.G];
        ed5 ed5Var2 = this.E;
        if (ed5Var != ed5Var2) {
            this.F = ed5Var2;
            this.E = ed5Var;
            if (ed5Var2 != null && z) {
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
        ed5 ed5Var;
        float f;
        ed5 ed5Var2;
        super.onDraw(canvas);
        RectF rectF = pl.P;
        ce5 ce5Var = this.I.a;
        rectF.set(ce5Var.getX() + ce5Var.P, ce5Var.getY() + ce5Var.O, (ce5Var.getX() + ce5Var.getMeasuredWidth()) - ce5Var.P, ce5Var.getY() + ce5Var.getMeasuredHeight() + ce5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) ce5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = ce5Var.b;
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
        ed5 ed5Var3 = this.E;
        if (ed5Var3 != null) {
            ed5Var3.b((int) (this.x - pl.M(100.0f)), (int) (this.w - pl.M(100.0f)), pl.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        el0 el0Var = this.e;
        el0Var.e(f11, 1.0f);
        float f12 = this.n;
        el0 el0Var2 = this.d;
        el0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (ed5Var2 = this.F) != null) {
                paint.setShader(ed5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (ed5Var = this.E) != null) {
                    paint.setShader(ed5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            el0Var.a(this.w, this.x, canvas, paint);
            el0Var2.a(this.w, this.x, canvas, paint);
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
        float M = pl.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (fd5.q5) {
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
            this.f.setColor(mo2.f(0.0f, wtb.w0(null, wtb.gh, false), wtb.w0(null, wtb.hh, false)));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
