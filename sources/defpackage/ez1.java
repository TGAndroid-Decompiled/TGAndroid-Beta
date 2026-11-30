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
public abstract class ez1 extends View implements iw5 {
    public final hn E;
    public final mm F;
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
    public final gn2[] R;
    public final mm S;
    public final w41 T;
    public boolean U;
    public final i94 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final mm b;
    public final mm b0;
    public final trb c;
    public final mm c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final hn f0;
    public float g0;
    public Drawable h;
    public dc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final ul n;
    public int n0;
    public int o0;
    public boolean p0;
    public final mm q0;
    public float r;
    public Drawable r0;
    public float s;
    public jl0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public ez1(int i, trb trbVar, Context context, boolean z) {
        super(context);
        v43 v43Var = v43.h;
        this.b = new mm(this, 0L, 260L, v43Var);
        this.F = new mm(this, 0L, 320L, v43Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new gn2[1];
        this.S = new mm(this, 0L, 420L, v43Var);
        this.T = new w41(this);
        this.V = new i94();
        this.b0 = new mm(this, 0L, 420L, v43Var);
        this.c0 = new mm(this, 0L, 500L, v43Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        hn hnVar = new hn(true, true, true);
        this.f0 = hnVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new mm(1.0f, this, 0L, 320L, v43Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = trbVar;
        this.H = z;
        hn hnVar2 = new hn(false, false, false);
        this.E = hnVar2;
        hnVar2.w(hl.M(15.0f));
        hnVar2.x(hl.o());
        hnVar2.u(-1);
        hnVar2.b = 3;
        hnVar2.setCallback(this);
        hnVar2.N = hl.q.x;
        this.e = b00.e(context, i);
        this.f = b00.e(context, i);
        this.h = b00.e(context, i);
        this.n = new ul(hl.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        hnVar.setCallback(this);
        hnVar.u(-1);
        hnVar.w(hl.M(12.0f));
        hnVar.x(hl.o());
        hnVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new dz1(this, (byte) 0));
        this.x0.addListener(new lb1(this, (byte) 10));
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

    public boolean d() {
        return true;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-hl.M(6.0f), -hl.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.y0;
        float M = hl.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - hl.M(6.0f);
        float M3 = (rectF.top + M) - hl.M(6.0f);
        canvas.drawCircle(M2, M3, hl.M(2.0f) + M, xrb.Gm);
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
        this.J.setBounds((int) (M2 - hl.M(8.0f)), (int) (M3 - hl.M(8.0f)), (int) (M2 + hl.M(8.0f)), (int) (M3 + hl.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - hl.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - hl.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void f(Canvas canvas, float f) {
        float S1;
        float S12;
        float V1;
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
                S1 = hl.S1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - hl.M(4.0f), f5) - this.P;
                V1 = getCircleHeight() * f5;
                S12 = ((getMeasuredHeight() - this.Q) - hl.M(4.0f)) - (V1 / 2.0f);
            } else {
                S1 = hl.S1(hl.S1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - hl.M(4.0f), f5) - this.P, getMeasuredWidth() - hl.M(9.0f), f6);
                S12 = hl.S1(((getMeasuredHeight() - this.Q) - hl.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - hl.M(24.0f), f6);
                V1 = hl.V1(f6, getCircleHeight(), hl.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.H) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float S13 = hl.S1(circleWidth, this.E.c() + hl.M(f2), f6) * f5;
            if (f5 > 0.0f && S13 > 0.0f && V1 > 0.0f) {
                RectF rectF = hl.P;
                float f7 = V1 / 2.0f;
                rectF.set(S1 - S13, S12 - f7, S1, f7 + S12);
                rectF.inset(-hl.M(4.0f), -hl.M(4.0f));
                float min = (Math.min(S13, V1) / 2.0f) + hl.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            hn hnVar = this.f0;
            float i2 = (1.0f - f6) * hnVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(hnVar.c() + hl.M(9.0f), hl.M(18.0f));
                if (this.t0) {
                    f3 = S1 - hl.M(50.0f);
                    f4 = (max / 2.0f) + (S12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + hl.M(2.0f)) * i2 * this.g0, paint);
            }
        }
        draw(canvas);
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
        return getMeasuredHeight() - hl.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - hl.M(8.0f);
    }

    public int getFillColor() {
        return xrb.v0(xrb.Pe, this.c);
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
        mm mmVar = this.b0;
        if (z && mmVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        mmVar.f = (int) j;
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
        hn hnVar = this.E;
        if (i2 > 0) {
            hnVar.t(h3b.Y0(false, "⭐️".concat(xd6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            hnVar.t("", z, true);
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
        return this instanceof z02;
    }

    public final void k() {
        int v0;
        boolean z = this.H;
        trb trbVar = this.c;
        if (z) {
            v0 = -1;
        } else {
            v0 = xrb.v0(xrb.Pe, trbVar);
        }
        int v02 = xrb.v0(xrb.Nl, trbVar);
        int v03 = xrb.v0(xrb.Tf, trbVar);
        if (v0 != this.u0 || v02 != this.v0 || v03 != this.w0) {
            this.u0 = v0;
            this.v0 = v02;
            this.w0 = v03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(180, Color.red(v02), Color.green(v02), Color.blue(v02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(v03, mode));
        }
        boolean z2 = this.H;
        Paint paint = this.G;
        if (z2) {
            paint.setColor(xrb.v0(xrb.Pe, trbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(fn2.o(-1, 75));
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
        if (d()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.w > 0) {
            f3 = 1.0f;
        }
        float circleWidth = this.P + getCircleWidth() + this.P;
        int M = hl.M(18.0f);
        if (this.H) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) hl.S1(circleWidth, hl.M(f2) + M + this.E.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(jl0 jl0Var) {
        this.s0 = jl0Var;
        jl0Var.s(hl.M(22.0f));
        this.s0.r(hl.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        xv3 xv3Var;
        TLRPC.TL_availableEffect Z0 = ef7.s1(wec.t0).Z0(j);
        if (Z0 != null) {
            xv3Var = bw3.g(Z0.emoticon);
        } else {
            xv3Var = null;
        }
        setEmoji(xv3Var);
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
        se4.a(this, z);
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
