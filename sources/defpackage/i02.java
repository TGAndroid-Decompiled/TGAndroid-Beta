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
public abstract class i02 extends View implements tz5 {
    public final ho E;
    public final fn F;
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
    public final wo2[] R;
    public final fn S;
    public final e61 T;
    public boolean U;
    public final eb4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final fn b;
    public final fn b0;
    public final ewb c;
    public final fn c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final ho f0;
    public float g0;
    public Drawable h;
    public nc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final nm n;
    public int n0;
    public int o0;
    public boolean p0;
    public final fn q0;
    public float r;
    public Drawable r0;
    public float s;
    public rm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public i02(int i, ewb ewbVar, Context context, boolean z) {
        super(context);
        r63 r63Var = r63.h;
        this.b = new fn(this, 0L, 260L, r63Var);
        this.F = new fn(this, 0L, 320L, r63Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new wo2[1];
        this.S = new fn(this, 0L, 420L, r63Var);
        this.T = new e61(this);
        this.V = new eb4((byte) 1);
        this.b0 = new fn(this, 0L, 420L, r63Var);
        this.c0 = new fn(this, 0L, 500L, r63Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        ho hoVar = new ho(true, true, true);
        this.f0 = hoVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new fn(1.0f, this, 0L, 320L, r63Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = ewbVar;
        this.H = z;
        ho hoVar2 = new ho(false, false, false);
        this.E = hoVar2;
        hoVar2.w(am.M(15.0f));
        hoVar2.x(am.o());
        hoVar2.u(-1);
        hoVar2.b = 3;
        hoVar2.setCallback(this);
        hoVar2.N = am.q.x;
        this.e = j10.e(context, i);
        this.f = j10.e(context, i);
        this.h = j10.e(context, i);
        this.n = new nm(am.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        hoVar.setCallback(this);
        hoVar.u(-1);
        hoVar.w(am.M(12.0f));
        hoVar.x(am.o());
        hoVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new h02(this, (byte) 0));
        this.x0.addListener(new l91(this, (byte) 12));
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
        float measuredWidth = (getMeasuredWidth() - am.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - am.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void draw(Canvas canvas) {
        if (!this.I) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-am.M(6.0f), -am.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.y0;
        float M = am.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - am.M(6.0f);
        float M3 = (rectF.top + M) - am.M(6.0f);
        canvas.drawCircle(M2, M3, am.M(2.0f) + M, jwb.Em);
        canvas.drawCircle(M2, M3, M, this.G);
        if (this.J == null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231985).mutate();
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
        this.J.setBounds((int) (M2 - am.M(8.0f)), (int) (M3 - am.M(8.0f)), (int) (M2 + am.M(8.0f)), (int) (M3 + am.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void e(Canvas canvas, float f) {
        float U1;
        float U12;
        float X1;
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
                U1 = am.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - am.M(4.0f), f5) - this.P;
                X1 = getCircleHeight() * f5;
                U12 = ((getMeasuredHeight() - this.Q) - am.M(4.0f)) - (X1 / 2.0f);
            } else {
                U1 = am.U1(am.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - am.M(4.0f), f5) - this.P, getMeasuredWidth() - am.M(9.0f), f6);
                U12 = am.U1(((getMeasuredHeight() - this.Q) - am.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - am.M(24.0f), f6);
                X1 = am.X1(f6, getCircleHeight(), am.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.H) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float U13 = am.U1(circleWidth, this.E.c() + am.M(f2), f6) * f5;
            if (f5 > 0.0f && U13 > 0.0f && X1 > 0.0f) {
                RectF rectF = am.P;
                float f7 = X1 / 2.0f;
                rectF.set(U1 - U13, U12 - f7, U1, f7 + U12);
                rectF.inset(-am.M(4.0f), -am.M(4.0f));
                float min = (Math.min(U13, X1) / 2.0f) + am.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            ho hoVar = this.f0;
            float i2 = (1.0f - f6) * hoVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(hoVar.c() + am.M(9.0f), am.M(18.0f));
                if (this.t0) {
                    f3 = U1 - am.M(50.0f);
                    f4 = (max / 2.0f) + (U12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + am.M(2.0f)) * i2 * this.g0, paint);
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
        return getMeasuredHeight() - am.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - am.M(8.0f);
    }

    public int getFillColor() {
        return jwb.w0(jwb.Pe, this.c);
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
        fn fnVar = this.b0;
        if (z && fnVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        fnVar.f = (int) j;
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
        ho hoVar = this.E;
        if (i2 > 0) {
            hoVar.t(t7b.a1(false, "⭐️".concat(jh6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            hoVar.t("", z, true);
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
        ewb ewbVar = this.c;
        if (z) {
            w0 = -1;
        } else {
            w0 = jwb.w0(jwb.Pe, ewbVar);
        }
        int w02 = jwb.w0(jwb.Ll, ewbVar);
        int w03 = jwb.w0(jwb.Tf, ewbVar);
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
            paint.setColor(jwb.w0(jwb.Pe, ewbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(vo2.o(-1, 75));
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
        int M = am.M(18.0f);
        if (this.H) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) am.U1(circleWidth, am.M(f2) + M + this.E.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i02.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(rm0 rm0Var) {
        this.s0 = rm0Var;
        rm0Var.s(am.M(22.0f));
        this.s0.r(am.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        wx3 wx3Var;
        TLRPC.TL_availableEffect Z0 = li7.s1(djc.t0).Z0(j);
        if (Z0 != null) {
            wx3Var = ay3.g(Z0.emoticon);
        } else {
            wx3Var = null;
        }
        setEmoji(wx3Var);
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
        ah4.a(this, z);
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
