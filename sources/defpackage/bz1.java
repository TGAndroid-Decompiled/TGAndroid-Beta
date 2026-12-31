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
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class bz1 extends View implements vx5 {
    public ValueAnimator A0;
    public final RectF B0;
    public final wo H;
    public final un I;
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
    public final fn2[] U;
    public final un V;
    public final a61 W;
    public boolean a;
    public boolean a0;
    public final un b;
    public final pa4 b0;
    public final wue c;
    public boolean c0;
    public int d;
    public float d0;
    public Drawable e;
    public final un e0;
    public Drawable f;
    public final un f0;
    private final Path g0;
    public Drawable h;
    public final Paint h0;
    public final wo i0;
    public float j0;
    public od k0;
    public final RectF l0;
    public ChatActivityEnterView m0;
    public final cn n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public float r;
    public int r0;
    public float s;
    public boolean s0;
    public final un t0;
    public Drawable u0;
    public cn0 v0;
    public long w;
    public boolean w0;
    public int x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public bz1(int i, wue wueVar, Context context, boolean z) {
        super(context);
        t43 t43Var = t43.h;
        this.b = new un(this, 0L, 260L, t43Var);
        this.I = new un(this, 0L, 320L, t43Var);
        this.J = new Paint(1);
        this.O = -1;
        this.P = -1;
        this.R = new Paint(1);
        this.U = new fn2[1];
        this.V = new un(this, 0L, 420L, t43Var);
        this.W = new a61(this);
        this.b0 = new pa4((byte) 1);
        this.e0 = new un(this, 0L, 420L, t43Var);
        this.f0 = new un(this, 0L, 500L, t43Var);
        this.g0 = new Path();
        Paint paint = new Paint(1);
        this.h0 = paint;
        wo woVar = new wo(true, true, true);
        this.i0 = woVar;
        this.j0 = 1.0f;
        this.l0 = new RectF();
        this.t0 = new un(1.0f, this, 0L, 320L, t43Var);
        this.B0 = new RectF();
        this.d = i;
        this.c = wueVar;
        this.K = z;
        wo woVar2 = new wo(false, false, false);
        this.H = woVar2;
        woVar2.w(pm.M(15.0f));
        woVar2.x(pm.o());
        woVar2.u(-1);
        woVar2.b = 3;
        woVar2.setCallback(this);
        woVar2.N = pm.q.x;
        this.e = c50.e(context, i);
        this.f = c50.e(context, i);
        this.h = c50.e(context, i);
        this.n = new cn(pm.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        woVar.setCallback(this);
        woVar.u(-1);
        woVar.w(pm.M(12.0f));
        woVar.x(pm.o());
        woVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.A0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.A0 = ofFloat;
        ofFloat.addUpdateListener(new ls1(this, (byte) 2));
        this.A0.addListener(new hz0(this, (byte) 14));
        this.A0.setDuration(180L);
        this.A0.setInterpolator(new OvershootInterpolator());
        this.A0.start();
    }

    public boolean b() {
        return false;
    }

    @Override
    public final void c(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - pm.M(4.0f)) - this.S;
        float measuredHeight = (getMeasuredHeight() - pm.M(4.0f)) - this.T;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void d(Canvas canvas, float f) {
        float V1;
        float V12;
        float Y1;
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
                V1 = pm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - pm.M(4.0f), f5) - this.S;
                Y1 = getCircleHeight() * f5;
                V12 = ((getMeasuredHeight() - this.T) - pm.M(4.0f)) - (Y1 / 2.0f);
            } else {
                V1 = pm.V1(pm.V1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - pm.M(4.0f), f5) - this.S, getMeasuredWidth() - pm.M(9.0f), f6);
                V12 = pm.V1(((getMeasuredHeight() - this.T) - pm.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - pm.M(24.0f), f6);
                Y1 = pm.Y1(f6, getCircleHeight(), pm.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.K) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float V13 = pm.V1(circleWidth, this.H.c() + pm.M(f2), f6) * f5;
            if (f5 > 0.0f && V13 > 0.0f && Y1 > 0.0f) {
                RectF rectF = pm.P;
                float f7 = Y1 / 2.0f;
                rectF.set(V1 - V13, V12 - f7, V1, f7 + V12);
                rectF.inset(-pm.M(4.0f), -pm.M(4.0f));
                float min = (Math.min(V13, Y1) / 2.0f) + pm.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            wo woVar = this.i0;
            float i2 = (1.0f - f6) * woVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(woVar.c() + pm.M(9.0f), pm.M(18.0f));
                if (this.w0) {
                    f3 = V1 - pm.M(50.0f);
                    f4 = (max / 2.0f) + (V12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.S) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.T) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + pm.M(2.0f)) * i2 * this.j0, paint);
            }
        }
        draw(canvas);
    }

    @Override
    public void draw(Canvas canvas) {
        if (!this.L) {
            super.draw(canvas);
            return;
        }
        canvas.saveLayerAlpha(-pm.M(6.0f), -pm.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.B0;
        float M = pm.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - pm.M(6.0f);
        float M3 = (rectF.top + M) - pm.M(6.0f);
        canvas.drawCircle(M2, M3, pm.M(2.0f) + M, ave.ym);
        canvas.drawCircle(M2, M3, M, this.J);
        if (this.M == null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231990).mutate();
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
        this.M.setBounds((int) (M2 - pm.M(8.0f)), (int) (M3 - pm.M(8.0f)), (int) (M2 + pm.M(8.0f)), (int) (M3 + pm.M(8.0f)));
        this.M.draw(canvas);
        canvas.restore();
    }

    public boolean e() {
        return false;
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
        this.i0.t(valueOf, z, true);
        invalidate();
    }

    public int getCircleHeight() {
        int i = this.P;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - pm.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.O;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - pm.M(8.0f);
    }

    public int getFillColor() {
        return ave.u0(ave.Je, this.c);
    }

    public final void h(boolean z) {
        long j;
        float f = -3.0f;
        if (this.c0 == z && ((!z || Math.abs(this.d0 - (-3.0f)) < 0.01f) && this.a0)) {
            return;
        }
        this.a0 = true;
        if (!this.c0 && z) {
            this.f0.f(true, 0.0f);
        }
        un unVar = this.e0;
        if (z && unVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        unVar.f = (int) j;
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
        wo woVar = this.H;
        if (i2 > 0) {
            woVar.t(n2b.h1(false, "⭐️".concat(rf6.E(j * Math.max(1, i), ',')), this.U), z, true);
        } else {
            woVar.t("", z, true);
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
        return this instanceof w02;
    }

    public final void k() {
        int u0;
        boolean z = this.K;
        wue wueVar = this.c;
        if (z) {
            u0 = -1;
        } else {
            u0 = ave.u0(ave.Je, wueVar);
        }
        int u02 = ave.u0(ave.Fl, wueVar);
        int u03 = ave.u0(ave.Nf, wueVar);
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
            paint.setColor(ave.u0(ave.Je, wueVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(en2.p(-1, 75));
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
        float circleWidth = this.S + getCircleWidth() + this.S;
        int M = pm.M(18.0f);
        if (this.K) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) pm.V1(circleWidth, pm.M(f2) + M + this.H.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(cn0 cn0Var) {
        this.v0 = cn0Var;
        cn0Var.s(pm.M(22.0f));
        this.v0.r(pm.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.O = i;
        this.P = i;
    }

    public void setEffect(long j) {
        sx3 sx3Var;
        alb b1 = gg7.w1(zhf.w0).b1(j);
        if (b1 != null) {
            sx3Var = wx3.g(b1.emoticon);
        } else {
            sx3Var = null;
        }
        setEmoji(sx3Var);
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
        of4.a(this, z);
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
