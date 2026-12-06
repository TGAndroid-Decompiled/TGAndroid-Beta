package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class h02 extends View implements ry5 {
    public final zn E;
    public final zm F;
    public final Paint G;
    public boolean H;
    public boolean I;
    public Drawable J;
    public int K;
    public int L;
    public int M;
    public int N;
    public final Paint O;
    public float P;
    public float Q;
    public final ro2[] R;
    public final zm S;
    public final z51 T;
    public boolean U;
    public final bb4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final zm b;
    public final zm b0;
    public final nvb c;
    public final zm c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final zn f0;
    public float g0;
    public Drawable h;
    public nc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final hm n;
    public int n0;
    public int o0;
    public boolean p0;
    public final zm q0;
    public float r;
    public Drawable r0;
    public float s;
    public lm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public h02(int i, nvb nvbVar, Context context, boolean z) {
        super(context);
        n63 n63Var = n63.h;
        this.b = new zm(this, 0L, 260L, n63Var);
        this.F = new zm(this, 0L, 320L, n63Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new ro2[1];
        this.S = new zm(this, 0L, 420L, n63Var);
        this.T = new z51(this);
        this.V = new bb4((byte) 1);
        this.b0 = new zm(this, 0L, 420L, n63Var);
        this.c0 = new zm(this, 0L, 500L, n63Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        zn znVar = new zn(true, true, true);
        this.f0 = znVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new zm(1.0f, this, 0L, 320L, n63Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = nvbVar;
        this.H = z;
        zn znVar2 = new zn(false, false, false);
        this.E = znVar2;
        znVar2.w(ul.M(15.0f));
        znVar2.x(ul.o());
        znVar2.u(-1);
        znVar2.b = 3;
        znVar2.setCallback(this);
        znVar2.N = ul.q.x;
        this.e = f10.e(context, i);
        this.f = f10.e(context, i);
        this.h = f10.e(context, i);
        this.n = new hm(ul.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        znVar.setCallback(this);
        znVar.u(-1);
        znVar.w(ul.M(12.0f));
        znVar.x(ul.o());
        znVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new lt1(this, (byte) 1));
        this.x0.addListener(new f91(this, (byte) 12));
        this.x0.setDuration(180L);
        this.x0.setInterpolator(new OvershootInterpolator());
        this.x0.start();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    @Override
    public final void d(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - ul.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - ul.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-ul.M(6.0f), -ul.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.y0;
        float M = ul.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - ul.M(6.0f);
        float M3 = (rectF.top + M) - ul.M(6.0f);
        canvas.drawCircle(M2, M3, ul.M(2.0f) + M, svb.Em);
        canvas.drawCircle(M2, M3, M, this.G);
        if (this.J == null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231983).mutate();
            this.J = mutate;
            int i = this.u0;
            this.K = i;
            mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        if (this.K != this.u0) {
            Drawable drawable = this.J;
            int i2 = this.u0;
            this.K = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.J.setBounds((int) (M2 - ul.M(8.0f)), (int) (M3 - ul.M(8.0f)), (int) (M2 + ul.M(8.0f)), (int) (M3 + ul.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void e(Canvas canvas, float f) {
        float T1;
        float T12;
        float W1;
        float f2;
        float f3;
        float f4;
        int i = this.N;
        if (i != 0) {
            Paint paint = this.O;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.N) * f));
            float f5 = this.S.c;
            float f6 = this.F.c;
            if (this.t0) {
                T1 = ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), f5) - this.P;
                W1 = getCircleHeight() * f5;
                T12 = ((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (W1 / 2.0f);
            } else {
                T1 = ul.T1(ul.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - ul.M(4.0f), f5) - this.P, getMeasuredWidth() - ul.M(9.0f), f6);
                T12 = ul.T1(((getMeasuredHeight() - this.Q) - ul.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - ul.M(24.0f), f6);
                W1 = ul.W1(f6, getCircleHeight(), ul.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.H) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float T13 = ul.T1(circleWidth, this.E.c() + ul.M(f2), f6) * f5;
            if (f5 > 0.0f && T13 > 0.0f && W1 > 0.0f) {
                RectF rectF = ul.P;
                float f7 = W1 / 2.0f;
                rectF.set(T1 - T13, T12 - f7, T1, f7 + T12);
                rectF.inset(-ul.M(4.0f), -ul.M(4.0f));
                float min = (Math.min(T13, W1) / 2.0f) + ul.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            zn znVar = this.f0;
            float i2 = (1.0f - f6) * znVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(znVar.c() + ul.M(9.0f), ul.M(18.0f));
                if (this.t0) {
                    f3 = T1 - ul.M(50.0f);
                    f4 = (max / 2.0f) + (T12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + ul.M(2.0f)) * i2 * this.g0, paint);
            }
        }
        draw(canvas);
    }

    public boolean f() {
        return true;
    }

    public final void g(int i, boolean z) {
        String valueOf;
        if (i <= 0) {
            valueOf = "";
        } else {
            valueOf = String.valueOf(i);
        }
        this.f0.t(valueOf, z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.M;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - ul.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - ul.M(8.0f);
    }

    public int getFillColor() {
        return svb.w0(svb.Pe, this.c);
    }

    public final void h(boolean z) {
        long j;
        float f = -3.0f;
        if (this.W == z && ((!z || Math.abs(this.a0 - (-3.0f)) < 0.01f) && this.U)) {
            return;
        }
        this.U = true;
        if (!this.W && z) {
            this.c0.e(true, 0.0f);
        }
        zm zmVar = this.b0;
        if (z && zmVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        zmVar.f = (int) j;
        this.W = z;
        if (!z) {
            f = 1.0f;
        }
        this.a0 = f;
        invalidate();
    }

    public final void i(int i, long j, boolean z) {
        if (this.w == j && this.x == i) {
            return;
        }
        this.w = j;
        this.x = i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z2 = false;
        zn znVar = this.E;
        if (i2 > 0) {
            znVar.t(c7b.Z0(false, "⭐️".concat(fg6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            znVar.t("", z, true);
        }
        if (!z) {
            if (this.w > 0) {
                z2 = true;
            }
            this.F.a(z2);
            return;
        }
        invalidate();
    }

    public boolean j() {
        return this instanceof d22;
    }

    public final void k() {
        int w0;
        boolean z = this.H;
        nvb nvbVar = this.c;
        if (z) {
            w0 = -1;
        } else {
            w0 = svb.w0(svb.Pe, nvbVar);
        }
        int w02 = svb.w0(svb.Ll, nvbVar);
        int w03 = svb.w0(svb.Tf, nvbVar);
        if (w0 != this.u0 || w02 != this.v0 || w03 != this.w0) {
            this.u0 = w0;
            this.v0 = w02;
            this.w0 = w03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(180, Color.red(w02), Color.green(w02), Color.blue(w02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(w03, mode));
        }
        boolean z2 = this.H;
        Paint paint = this.G;
        if (z2) {
            paint.setColor(svb.w0(svb.Pe, nvbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(qo2.o(-1, 75));
        }
    }

    public final int l() {
        getMeasuredHeight();
        return m();
    }

    public final int m() {
        float f;
        float f2;
        float f3 = 0.0f;
        if (f()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.w > 0) {
            f3 = 1.0f;
        }
        float circleWidth = this.P + getCircleWidth() + this.P;
        int M = ul.M(18.0f);
        if (this.H) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) ul.T1(circleWidth, ul.M(f2) + M + this.E.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h02.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(lm0 lm0Var) {
        this.s0 = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.s0.r(ul.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        ux3 ux3Var;
        TLRPC.TL_availableEffect Z0 = qh7.s1(uic.t0).Z0(j);
        if (Z0 != null) {
            ux3Var = yx3.g(Z0.emoticon);
        } else {
            ux3Var = null;
        }
        setEmoji(ux3Var);
    }

    public void setEmoji(Drawable drawable) {
        this.n.g(drawable, true);
    }

    public void setEphemeralFactor(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setIconDimmed(boolean z) {
        if (this.a != z) {
            this.a = z;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.T.c(z);
    }

    public void setResourceId(int i) {
        if (this.d != i) {
            this.d = i;
            this.e = getContext().getResources().getDrawable(i).mutate();
            this.f = getContext().getResources().getDrawable(i).mutate();
            this.h = getContext().getResources().getDrawable(i).mutate();
            invalidate();
        }
    }

    public void setSameWidthFactor(float f) {
        if (this.s != f) {
            this.s = f;
            invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    public void setScrimViewBackgroundColor(int i) {
        this.N = i;
        this.O.setColor(i);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0 && drawable != this.n && drawable != this.E && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
