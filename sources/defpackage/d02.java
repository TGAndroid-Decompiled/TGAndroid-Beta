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
public abstract class d02 extends View implements cy5 {
    public final un E;
    public final um F;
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
    public final no2[] R;
    public final um S;
    public final u51 T;
    public boolean U;
    public final ya4 V;
    public boolean W;
    public boolean a;
    public float a0;
    public final um b;
    public final um b0;
    public final stb c;
    public final um c0;
    public int d;
    private final Path d0;
    public Drawable e;
    public final Paint e0;
    public Drawable f;
    public final un f0;
    public float g0;
    public Drawable h;
    public lc h0;
    public final RectF i0;
    public ChatActivityEnterView j0;
    public float k0;
    public float l0;
    public float m0;
    public final cm n;
    public int n0;
    public int o0;
    public boolean p0;
    public final um q0;
    public float r;
    public Drawable r0;
    public float s;
    public hm0 s0;
    public boolean t0;
    public int u0;
    public int v0;
    public long w;
    public int w0;
    public int x;
    public ValueAnimator x0;
    public boolean y;
    public final RectF y0;

    public d02(int i, stb stbVar, Context context, boolean z) {
        super(context);
        k63 k63Var = k63.h;
        this.b = new um(this, 0L, 260L, k63Var);
        this.F = new um(this, 0L, 320L, k63Var);
        this.G = new Paint(1);
        this.L = -1;
        this.M = -1;
        this.O = new Paint(1);
        this.R = new no2[1];
        this.S = new um(this, 0L, 420L, k63Var);
        this.T = new u51(this);
        this.V = new ya4((byte) 1);
        this.b0 = new um(this, 0L, 420L, k63Var);
        this.c0 = new um(this, 0L, 500L, k63Var);
        this.d0 = new Path();
        Paint paint = new Paint(1);
        this.e0 = paint;
        un unVar = new un(true, true, true);
        this.f0 = unVar;
        this.g0 = 1.0f;
        this.i0 = new RectF();
        this.q0 = new um(1.0f, this, 0L, 320L, k63Var);
        this.y0 = new RectF();
        this.d = i;
        this.c = stbVar;
        this.H = z;
        un unVar2 = new un(false, false, false);
        this.E = unVar2;
        unVar2.w(pl.M(15.0f));
        unVar2.x(pl.o());
        unVar2.u(-1);
        unVar2.b = 3;
        unVar2.setCallback(this);
        unVar2.N = pl.q.x;
        this.e = a10.e(context, i);
        this.f = a10.e(context, i);
        this.h = a10.e(context, i);
        this.n = new cm(pl.M(14.0f), this);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        unVar.setCallback(this);
        unVar.u(-1);
        unVar.w(pl.M(12.0f));
        unVar.x(pl.o());
        unVar.b = 17;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new ht1(this, (byte) 1));
        this.x0.addListener(new a91(this, (byte) 12));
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
        canvas.saveLayerAlpha(-pl.M(6.0f), -pl.M(6.0f), getWidth(), getHeight(), 255, 31);
        super.draw(canvas);
        RectF rectF = this.y0;
        float M = pl.M(18.0f) / 2.0f;
        float M2 = (rectF.left + M) - pl.M(6.0f);
        float M3 = (rectF.top + M) - pl.M(6.0f);
        canvas.drawCircle(M2, M3, pl.M(2.0f) + M, wtb.Gm);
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
        this.J.setBounds((int) (M2 - pl.M(8.0f)), (int) (M3 - pl.M(8.0f)), (int) (M2 + pl.M(8.0f)), (int) (M3 + pl.M(8.0f)));
        this.J.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        float measuredWidth = (getMeasuredWidth() - pl.M(4.0f)) - this.P;
        float measuredHeight = (getMeasuredHeight() - pl.M(4.0f)) - this.Q;
        rectF.set(measuredWidth - getCircleWidth(), measuredHeight - getCircleHeight(), measuredWidth, measuredHeight);
    }

    @Override
    public final void f(Canvas canvas, float f) {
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
                T1 = pl.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - pl.M(4.0f), f5) - this.P;
                W1 = getCircleHeight() * f5;
                T12 = ((getMeasuredHeight() - this.Q) - pl.M(4.0f)) - (W1 / 2.0f);
            } else {
                T1 = pl.T1(pl.T1(getMeasuredWidth() - (getMeasuredHeight() / 2.0f), getMeasuredWidth() - pl.M(4.0f), f5) - this.P, getMeasuredWidth() - pl.M(9.0f), f6);
                T12 = pl.T1(((getMeasuredHeight() - this.Q) - pl.M(4.0f)) - (getCircleHeight() / 2.0f), getMeasuredHeight() - pl.M(24.0f), f6);
                W1 = pl.W1(f6, getCircleHeight(), pl.M(32.0f)) * f5;
            }
            float circleWidth = getCircleWidth();
            if (this.H) {
                f2 = 20.0f;
            } else {
                f2 = 22.0f;
            }
            float T13 = pl.T1(circleWidth, this.E.c() + pl.M(f2), f6) * f5;
            if (f5 > 0.0f && T13 > 0.0f && W1 > 0.0f) {
                RectF rectF = pl.P;
                float f7 = W1 / 2.0f;
                rectF.set(T1 - T13, T12 - f7, T1, f7 + T12);
                rectF.inset(-pl.M(4.0f), -pl.M(4.0f));
                float min = (Math.min(T13, W1) / 2.0f) + pl.M(4.0f);
                canvas.drawRoundRect(rectF, min, min, paint);
            }
            un unVar = this.f0;
            float i2 = (1.0f - f6) * unVar.i();
            if (i2 > 0.0f) {
                float max = Math.max(unVar.c() + pl.M(9.0f), pl.M(18.0f));
                if (this.t0) {
                    f3 = T1 - pl.M(50.0f);
                    f4 = (max / 2.0f) + (T12 - (getCircleHeight() / 2.0f));
                } else {
                    float f8 = max / 2.0f;
                    float measuredWidth = (getMeasuredWidth() - this.P) - f8;
                    float measuredHeight = (getMeasuredHeight() - this.Q) - f8;
                    f3 = measuredWidth;
                    f4 = measuredHeight;
                }
                canvas.drawCircle(f3, f4, ((max / 2.0f) + pl.M(2.0f)) * i2 * this.g0, paint);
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
        return getMeasuredHeight() - pl.M(8.0f);
    }

    public int getCircleWidth() {
        int i = this.L;
        if (i >= 0) {
            return i;
        }
        return getMeasuredHeight() - pl.M(8.0f);
    }

    public int getFillColor() {
        return wtb.v0(wtb.Pe, this.c);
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
        um umVar = this.b0;
        if (z && umVar.c >= 1.0f) {
            j = 650;
        } else {
            j = 0;
        }
        umVar.f = (int) j;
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
        un unVar = this.E;
        if (i2 > 0) {
            unVar.t(f5b.Z0(false, "⭐️".concat(qf6.E(j * Math.max(1, i), ',')), this.R), z, true);
        } else {
            unVar.t("", z, true);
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
        return this instanceof z12;
    }

    public final void k() {
        int v0;
        boolean z = this.H;
        stb stbVar = this.c;
        if (z) {
            v0 = -1;
        } else {
            v0 = wtb.v0(wtb.Pe, stbVar);
        }
        int v02 = wtb.v0(wtb.Nl, stbVar);
        int v03 = wtb.v0(wtb.Tf, stbVar);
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
            paint.setColor(wtb.v0(wtb.Pe, stbVar));
        } else if (j()) {
            paint.setColor(getFillColor());
        } else {
            paint.setColor(mo2.o(-1, 75));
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
        int M = pl.M(18.0f);
        if (this.H) {
            f2 = 20.0f;
        } else {
            f2 = 22.0f;
        }
        return (int) pl.T1(circleWidth, pl.M(f2) + M + this.E.d, f3 * f);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d02.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setBlurredBackgroundDrawable(hm0 hm0Var) {
        this.s0 = hm0Var;
        hm0Var.s(pl.M(22.0f));
        this.s0.r(pl.M(4.0f));
    }

    public void setCircleSize(int i) {
        this.L = i;
        this.M = i;
    }

    public void setEffect(long j) {
        px3 px3Var;
        TLRPC.TL_availableEffect Z0 = ah7.s1(ygc.t0).Z0(j);
        if (Z0 != null) {
            px3Var = tx3.g(Z0.emoticon);
        } else {
            px3Var = null;
        }
        setEmoji(px3Var);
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
        en4.a(this, z);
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
