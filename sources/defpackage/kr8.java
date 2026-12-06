package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public class kr8 extends FrameLayout implements af6 {
    public final mf1 E;
    public boolean F;
    public final g99 G;
    public boolean H;
    public boolean I;
    public g03 J;
    public boolean K;
    public boolean L;
    public final zm M;
    public final zm N;
    public xj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final nvb c;
    public float d;
    public boolean e;
    public final ir8 f;
    public final ir8 h;
    public final int n;
    public boolean r;
    public float s;
    public final jr8 w;
    public ValueAnimator x;
    Path y;

    public kr8(int i, nvb nvbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new zm(this);
        this.N = new zm(this);
        this.P = 0.0f;
        this.n = i;
        mf1 mf1Var = new mf1();
        this.E = mf1Var;
        mf1Var.n = 1.2f;
        mf1Var.k = false;
        mf1Var.m = 4.0f;
        LinearLayout j = to9.j(context, 0);
        ir8 ir8Var = new ir8(this, context, (byte) 0);
        this.f = ir8Var;
        ir8Var.b(0.35f, 350L, n63.h);
        ir8Var.setGravity(17);
        ir8Var.setTextColor(-1);
        ir8Var.setTextSize(ul.M(14.0f));
        ir8Var.setTypeface(ul.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        jr8 jr8Var = new jr8(this, context);
        this.w = jr8Var;
        jr8Var.addView(j, n0f.e(-2, -2, 17));
        int o = qo2.o(-1, 120);
        jr8Var.setBackground(svb.i0(i, i, i, i, 0, o, o));
        j.addView(ir8Var, n0f.r(-2, -2, 16));
        j.addView((View) imageView, n0f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(jr8Var);
        setOutlineProvider(wpc.b);
        setClipToOutline(true);
        b7f.b(this, 0.02f, 1.2f);
        if (z) {
            ir8 ir8Var2 = new ir8(this, context, (byte) 1);
            this.h = ir8Var2;
            ir8Var2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
            ir8Var2.setGravity(17);
            qwb.U(ir8Var2, svb.Hi, nvbVar);
            ir8Var2.setTextSize(ul.M(14.0f));
            ir8Var2.setTypeface(ul.o());
            ir8Var2.getDrawable().K = true;
            int M = ul.M(8.0f);
            int o2 = qo2.o(-1, 120);
            ir8Var2.setBackground(svb.i0(M, M, M, M, 0, o2, o2));
            addView(ir8Var2);
            paint.setColor(svb.w0(svb.Di, nvbVar));
            this.b = true;
            this.c = nvbVar;
            e();
        }
    }

    @Override
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        ir8 ir8Var = this.f;
        if (z && ir8Var.c.h()) {
            ir8Var.a();
        }
        ir8Var.c(str, z, true);
        jr8 jr8Var = this.w;
        jr8Var.setContentDescription(str);
        if (!this.L) {
            jr8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        ir8 ir8Var = this.h;
        ir8Var.c(charSequence, z2, true);
        ir8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.x.cancel();
        }
        float f = 0.0f;
        if (!z) {
            if (this.r) {
                f = 1.0f;
            }
            this.s = f;
            e();
            return;
        }
        float f2 = this.s;
        if (this.r) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.x = ofFloat;
        ofFloat.addUpdateListener(new ff0(this, (byte) 10));
        this.x.addListener(new m58(this, (byte) 22));
        this.x.setDuration(250L);
        this.x.setInterpolator(n63.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        g03 g03Var = this.J;
        ir8 ir8Var = this.h;
        if (g03Var != null) {
            f03 f03Var = g03Var.a;
            if (f03Var.h == 0) {
                M = 0;
            } else {
                M = ul.M(11.0f) + f03Var.s;
            }
            zm zmVar = this.M;
            zmVar.e(false, ((M * 0.85f) + ul.M(3.0f)) / 2.0f);
            float e = (ir8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + ul.M(3.0f);
            zm zmVar2 = this.N;
            zmVar2.e(false, e);
            ir8Var.setTranslationX(-zmVar.c);
            this.J.setTranslationX(zmVar2.c - zmVar.c);
        } else if (ir8Var != null) {
            ir8Var.setTranslationX(0.0f);
        }
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        nvb nvbVar = this.c;
        boolean z = this.b;
        int i2 = this.n;
        Paint paint = this.a;
        if (i != 0 || !this.F) {
            boolean z2 = this.e;
            float f = this.d;
            if (z2) {
                float f2 = f + 0.016f;
                this.d = f2;
                if (f2 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f3 = f - 0.016f;
                this.d = f3;
                if (f3 < 1.0f) {
                    this.e = true;
                }
            }
            if (this.K) {
                xr8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, xr8.d().e());
            } else {
                if (z) {
                    paint.setColor(svb.w0(svb.Di, nvbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = j21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            mf1 mf1Var = this.E;
            mf1Var.f = measuredWidth;
            mf1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(svb.w0(svb.Di, nvbVar));
            }
            paint.setAlpha((int) (this.s * 255.0f));
            if (this.s != 1.0f) {
                this.y.rewind();
                this.y.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.s, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.y);
                float f6 = i2;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            } else {
                float f7 = i2;
                canvas.drawRoundRect(rectF, f7, f7, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i;
        float f = this.s;
        ir8 ir8Var = this.h;
        ir8Var.setAlpha(f);
        ir8Var.setTranslationY((1.0f - this.s) * ul.M(12.0f));
        jr8 jr8Var = this.w;
        jr8Var.setAlpha(1.0f - this.s);
        jr8Var.setTranslationY((-ul.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        jr8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        ir8Var.setVisibility(i2);
        invalidate();
    }

    public g99 getIconView() {
        return this.G;
    }

    public ao getTextView() {
        return this.f;
    }

    @Override
    public final boolean isEnabled() {
        return this.w.isEnabled();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.w.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setIcon(int i) {
        g99 g99Var = this.G;
        g99Var.f(i, 24, 24, null);
        mf1 mf1Var = this.E;
        mf1Var.g = 2.0f;
        mf1Var.p = new dk8(this, (byte) 9);
        invalidate();
        g99Var.setVisibility(0);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        if (this.Q != z) {
            ValueAnimator valueAnimator = this.R;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.R = null;
            }
            float f2 = this.P;
            this.Q = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.R = ofFloat;
            ofFloat.addUpdateListener(new ud6(this, (byte) 19));
            this.R.addListener(new oi4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(n63.h);
            this.R.start();
        }
    }

    public kr8(nvb nvbVar, Context context, boolean z) {
        this(ul.M(8.0f), nvbVar, context, z);
    }
}
