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
public abstract class j12 extends View implements x56 {
    public ValueAnimator A0;
    public final RectF B0;
    public final jo H;
    public final hn I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public final Paint R;
    public float S;
    public float T;
    public final mq2[] U;
    public final hn V;
    public final v61 W;
    public boolean a;
    public boolean a0;
    public final hn b;
    public final if4 b0;
    public final f6c c;
    public boolean c0;
    public int d;
    public float d0;
    public Drawable e;
    public final hn e0;
    public Drawable f;
    public final hn f0;
    private final Path g0;
    public Drawable h;
    public final Paint h0;
    public final jo i0;
    public float j0;
    public oc k0;
    public final RectF l0;
    public ChatActivityEnterView m0;
    public final pm n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public float r;
    public int r0;
    public float s;
    public boolean s0;
    public final hn t0;
    public Drawable u0;
    public hn0 v0;
    public long w;
    public boolean w0;
    public int x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public j12(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        i83 i83Var = i83.h;
        this.b = new hn(this, 0L, 260L, i83Var);
        this.I = new hn(this, 0L, 320L, i83Var);
        this.J = new Paint(1);
        this.O = -1;
        this.P = -1;
        this.R = new Paint(1);
        this.U = new mq2[1];
        this.V = new hn(this, 0L, 420L, i83Var);
        this.W = new v61(this);
        this.b0 = new if4((byte) 1);
        this.e0 = new hn(this, 0L, 420L, i83Var);
        this.f0 = new hn(this, 0L, 500L, i83Var);
        this.g0 = new Path();
        Paint paint = new Paint(1);
        this.h0 = paint;
        jo joVar = new jo(true, true, true);
        this.i0 = joVar;
        this.j0 = 1.0f;
        this.l0 = new RectF();
        this.t0 = new hn(1.0f, this, 0L, 320L, i83Var);
        this.B0 = new RectF();
        this.d = i;
        this.c = f6cVar;
        this.K = z;
        jo joVar2 = new jo(false, false, false);
        this.H = joVar2;
        joVar2.w(cm.M(15.0f));
        joVar2.x(cm.o());
        joVar2.u(-1);
        joVar2.b = 3;
        joVar2.setCallback(this);
        joVar2.N = cm.q.x;
        this.e = y40.e(context, i);
        this.f = y40.e(context, i);
        this.h = y40.e(context, i);
        this.n = new pm(cm.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        joVar.setCallback(this);
        joVar.u(-1);
        joVar.w(cm.M(12.0f));
        joVar.x(cm.o());
        joVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.A0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.A0 = ofFloat;
        ofFloat.addUpdateListener(new h12(this, (byte) 1));
        this.A0.addListener(new fa1(this, (byte) 13));
        this.A0.setDuration(180L);
        this.A0.setInterpolator(new OvershootInterpolator());
        this.A0.start();
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    @Override
    public final void d(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - cm.M(4.0f)) - this.S;
        float measuredHeight = (getMeasuredHeight() - cm.M(4.0f)) - this.T;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public void draw(Canvas canvas) {
        if (!this.L) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-cm.M(6.0f), -cm.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.B0;
        float M = cm.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - cm.M(6.0f);
        float M3 = (rectF.top + M) - cm.M(6.0f);
        canvas.drawCircle(M2, M3, cm.M(2.0f) + M, j6c.ym);
        canvas.drawCircle(M2, M3, M, this.J);
        if (this.M == null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231989).mutate();
            this.M = mutate;
            int i = this.x0;
            this.N = i;
            mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        if (this.N != this.x0) {
            Drawable drawable = this.M;
            int i2 = this.x0;
            this.N = i2;
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.M.setBounds((int) (M2 - cm.M(8.0f)), (int) (M3 - cm.M(8.0f)), (int) (M2 + cm.M(8.0f)), (int) (M3 + cm.M(8.0f)));
        this.M.draw(canvas);
        canvas.restore();
    }

    public boolean e() {
        return true;
    }

    @Override
    public final void f(Canvas canvas, float f) {
        float U1;
        float U12;
        float X1;
        float f2;
        float f3;
        float f4;
        int i = this.Q;
        if (i != 0) {
            Paint paint = this.R;
            paint.setColor(i);
            paint.setAlpha((int) (Color.alpha(this.Q) * f));
            float f5 = this.V.c;
            float f6 = this.I.c;
            if (this.w0) {
                U1 = cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), f5) - this.S;
                X1 = getCircleHeight() * f5;
                U12 = ((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (X1 / 2.0f);
            } else {
                U1 = cm.U1(cm.U1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.M(4.0f), f5) - this.S, getMeasuredWidth() - cm.M(9.0f), f6);
                U12 = cm.U1(((getMeasuredHeight() - this.T) - cm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - cm.M(24.0f), f6);
                X1 = cm.X1(f6, getCircleHeight(), cm.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.K) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float U13 = cm.U1(circleWidth, this.H.c() + cm.M(f2), f6) * f5;
            if (f5 > 0.0f && U13 > 0.0f && X1 > 0.0f) {
                RectF rectF = cm.P;
                float f7 = X1 / 2.0f;
                rectF.set(U1 - U13, U12 - f7, U1, f7 + U12);
                rectF.inset(-cm.M(4.0f), -cm.M(4.0f));
                float min = (Math.min(U13, X1) / 2.0f) + cm.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            jo joVar = this.i0;
            float i2 = (1.0f - f6) * joVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(joVar.c() + cm.M(9.0f), cm.M(18.0f));
                if (this.w0) {
                    f3 = U1 - cm.M(50.0f);
                    f4 = (max / 2.0f) + (U12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.S) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.T) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + cm.M(2.0f)) * i2 * this.j0, paint);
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
        this.i0.t(valueOf, z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.P;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - cm.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.O;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - cm.M(8.0f);
    }

    public int getFillColor() {
        return j6c.u0(j6c.Je, this.c);
    }

    public final void h(boolean z) {
        long j;
        float f = -3.0f;
        if (this.c0 == z && ((!z || Math.abs(this.d0 - (-3.0f)) < 0.01f) && this.a0)) {
            return;
        }
        this.a0 = true;
        if (!this.c0 && z) {
            this.f0.e(true, 0.0f);
        }
        hn hnVar = this.e0;
        if (z && hnVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        hnVar.f = (int) j;
        this.c0 = z;
        if (!z) {
            f = 1.0f;
        }
        this.d0 = f;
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
        jo joVar = this.H;
        if (i2 > 0) {
            joVar.t(fhb.h1(false, "⭐️".concat(on6.E(j * Math.max(1, i), ',')), this.U), z, true);
        } else {
            joVar.t("", z, true);
        }
        if (!z) {
            if (this.w > 0) {
                z2 = true;
            }
            this.I.a(z2);
            return;
        }
        invalidate();
    }

    public boolean j() {
        return this instanceof f32;
    }

    public final void k() {
        int u0;
        boolean z = this.K;
        f6c f6cVar = this.c;
        if (z) {
            u0 = -1;
        } else {
            u0 = j6c.u0(j6c.Je, f6cVar);
        }
        int u02 = j6c.u0(j6c.Fl, f6cVar);
        int u03 = j6c.u0(j6c.Nf, f6cVar);
        if (u0 != this.x0 || u02 != this.y0 || u03 != this.z0) {
            this.x0 = u0;
            this.y0 = u02;
            this.z0 = u03;
            Drawable drawable = this.e;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
            this.f.setColorFilter(new PorterDuffColorFilter(Color.argb(180, Color.red(u02), Color.green(u02), Color.blue(u02)), mode));
            this.h.setColorFilter(new PorterDuffColorFilter(u03, mode));
        }
        boolean z2 = this.K;
        Paint paint = this.J;
        if (z2) {
            paint.setColor(j6c.u0(j6c.Je, f6cVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(lq2.o(-1, 75));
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
        if (e()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.w > 0) {
            f3 = 1.0f;
        }
        float circleWidth = this.S + getCircleWidth() + this.S;
        int M = cm.M(18.0f);
        if (this.K) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) cm.U1(circleWidth, cm.M(f2) + M + this.H.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j12.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j12.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(hn0 hn0Var) {
        this.v0 = hn0Var;
        hn0Var.s(cm.M(22.0f));
        this.v0.r(cm.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.O = i;
        this.P = i;
    }

    public void setEffect(long j) {
        i14 i14Var;
        TLRPC.TL_availableEffect Z0 = ep7.s1(ztc.w0).Z0(j);
        if (Z0 != null) {
            i14Var = m14.g(Z0.emoticon);
        } else {
            i14Var = null;
        }
        setEmoji(i14Var);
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
        if (this.L == z) {
            return;
        }
        this.L = z;
        invalidate();
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.W.c(z);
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
        nk4.b(this, z);
    }

    public void setScrimViewBackgroundColor(int i) {
        this.Q = i;
        this.R.setColor(i);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i0 && drawable != this.n && drawable != this.H && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
