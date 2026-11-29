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
public abstract class a02 extends View implements aw5 {
    public final io E;
    public final mn F;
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
    public final do2[] R;
    public final mn S;
    public final v51 T;
    public boolean U;
    public final aa4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final mn b;
    public final mn b0;
    public final wqb c;
    public final mn c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final io f0;
    public float g0;
    public Drawable h;
    public ed h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final um n;
    public int n0;
    public int o0;
    public boolean p0;
    public final mn q0;
    public float r;
    public Drawable r0;
    public float s;
    public jm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public a02(int i, wqb wqbVar, Context context, boolean z) {
        super(context);
        r53 r53Var = r53.h;
        this.b = new mn(this, 0L, 260L, r53Var);
        this.F = new mn(this, 0L, 320L, r53Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new do2[1];
        this.S = new mn(this, 0L, 420L, r53Var);
        this.T = new v51(this);
        this.V = new aa4();
        this.b0 = new mn(this, 0L, 420L, r53Var);
        this.c0 = new mn(this, 0L, 500L, r53Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        io ioVar = new io(true, true, true);
        this.f0 = ioVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new mn(1.0f, this, 0L, 320L, r53Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = wqbVar;
        this.H = z;
        io ioVar2 = new io(false, false, false);
        this.E = ioVar2;
        ioVar2.w(hm.L(15.0f));
        ioVar2.x(hm.o());
        ioVar2.u(-1);
        ioVar2.b = 3;
        ioVar2.setCallback(this);
        ioVar2.N = hm.q.x;
        this.e = b10.e(context, i);
        this.f = b10.e(context, i);
        this.h = b10.e(context, i);
        this.n = new um(hm.L(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        ioVar.setCallback(this);
        ioVar.u(-1);
        ioVar.w(hm.L(12.0f));
        ioVar.x(hm.o());
        ioVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new ft1(this, (byte) 1));
        this.x0.addListener(new c91(this, (byte) 12));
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
        canvas.saveLayerAlpha(-hm.L(6.0f), -hm.L(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.y0;
        float L = hm.L(18.0f) / 2.0f;
        float L2 = (rectF.left + L) - hm.L(6.0f);
        float L3 = (rectF.top + L) - hm.L(6.0f);
        canvas.drawCircle(L2, L3, hm.L(2.0f) + L, brb.Gm);
        canvas.drawCircle(L2, L3, L, this.G);
        if (this.J == null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231981).mutate();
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
        this.J.setBounds((int) (L2 - hm.L(8.0f)), (int) (L3 - hm.L(8.0f)), (int) (L2 + hm.L(8.0f)), (int) (L3 + hm.L(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - hm.L(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - hm.L(4.0f)) - this.Q;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void f(Canvas canvas, float f) {
        float R1;
        float R12;
        float U1;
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
                R1 = hm.R1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - hm.L(4.0f), f5) - this.P;
                U1 = getCircleHeight() * f5;
                R12 = ((getMeasuredHeight() - this.Q) - hm.L(4.0f)) - (U1 / 2.0f);
            } else {
                R1 = hm.R1(hm.R1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - hm.L(4.0f), f5) - this.P, getMeasuredWidth() - hm.L(9.0f), f6);
                R12 = hm.R1(((getMeasuredHeight() - this.Q) - hm.L(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - hm.L(24.0f), f6);
                U1 = hm.U1(f6, getCircleHeight(), hm.L(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.H) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float R13 = hm.R1(circleWidth, this.E.c() + hm.L(f2), f6) * f5;
            if (f5 > 0.0f && R13 > 0.0f && U1 > 0.0f) {
                RectF rectF = hm.P;
                float f7 = U1 / 2.0f;
                rectF.set(R1 - R13, R12 - f7, R1, f7 + R12);
                rectF.inset(-hm.L(4.0f), -hm.L(4.0f));
                float min = (Math.min(R13, U1) / 2.0f) + hm.L(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            io ioVar = this.f0;
            float i2 = (1.0f - f6) * ioVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(ioVar.c() + hm.L(9.0f), hm.L(18.0f));
                if (this.t0) {
                    f3 = R1 - hm.L(50.0f);
                    f4 = (max / 2.0f) + (R12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + hm.L(2.0f)) * i2 * this.g0, paint);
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
        return getMeasuredHeight() - hm.L(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - hm.L(8.0f);
    }

    public int getFillColor() {
        return brb.v0(brb.Pe, this.c);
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
        mn mnVar = this.b0;
        if (z && mnVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        mnVar.f = (int) j;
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
        io ioVar = this.E;
        if (i2 > 0) {
            ioVar.t(h2b.Z0(false, "⭐️".concat(nd6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            ioVar.t("", z, true);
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
        return this instanceof v12;
    }

    public final void k() {
        int v0;
        boolean z = this.H;
        wqb wqbVar = this.c;
        if (z) {
            v0 = -1;
        } else {
            v0 = brb.v0(brb.Pe, wqbVar);
        }
        int v02 = brb.v0(brb.Nl, wqbVar);
        int v03 = brb.v0(brb.Tf, wqbVar);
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
            paint.setColor(brb.v0(brb.Pe, wqbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(co2.p(-1, 75));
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
        int L = hm.L(18.0f);
        if (this.H) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) hm.R1(circleWidth, hm.L(f2) + L + this.E.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a02.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(jm0 jm0Var) {
        this.s0 = jm0Var;
        jm0Var.s(hm.L(22.0f));
        this.s0.r(hm.L(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        qw3 qw3Var;
        TLRPC.TL_availableEffect a1 = ye7.t1(aec.t0).a1(j);
        if (a1 != null) {
            qw3Var = uw3.g(a1.emoticon);
        } else {
            qw3Var = null;
        }
        setEmoji(qw3Var);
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
        te4.a(this, z);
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
