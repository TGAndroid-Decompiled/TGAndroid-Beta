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
public class fp8 extends FrameLayout implements pd6 {
    public final te1 E;
    public boolean F;
    public final w69 G;
    public boolean H;
    public boolean I;
    public iz2 J;
    public boolean K;
    public boolean L;
    public final lm M;
    public final lm N;
    public fj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final atb c;
    public float d;
    public boolean e;
    public final dp8 f;
    public final dp8 h;
    public final int n;
    public boolean r;
    public float s;
    public final ep8 w;
    public ValueAnimator x;
    Path y;

    public fp8(int i, atb atbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new lm(this);
        this.N = new lm(this);
        this.P = 0.0f;
        this.n = i;
        te1 te1Var = new te1();
        this.E = te1Var;
        te1Var.n = 1.2f;
        te1Var.k = false;
        te1Var.m = 4.0f;
        LinearLayout i2 = nm9.i(context, 0);
        dp8 dp8Var = new dp8(this, context, (byte) 0);
        this.f = dp8Var;
        dp8Var.b(0.35f, 350L, q53.h);
        dp8Var.setGravity(17);
        dp8Var.setTextColor(-1);
        dp8Var.setTextSize(gl.M(14.0f));
        dp8Var.setTypeface(gl.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        ep8 ep8Var = new ep8(this, context);
        this.w = ep8Var;
        ep8Var.addView(i2, vxe.e(-2, -2, 17));
        int o = yn2.o(-1, 120);
        ep8Var.setBackground(etb.i0(i, i, i, i, 0, o, o));
        i2.addView(dp8Var, vxe.r(-2, -2, 16));
        i2.addView((View) imageView, vxe.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(ep8Var);
        setOutlineProvider(fnc.b);
        setClipToOutline(true);
        g4f.b(this, 0.02f, 1.2f);
        if (z) {
            dp8 dp8Var2 = new dp8(this, context, (byte) 1);
            this.h = dp8Var2;
            dp8Var2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            dp8Var2.setGravity(17);
            cub.U(dp8Var2, etb.Ji, atbVar);
            dp8Var2.setTextSize(gl.M(14.0f));
            dp8Var2.setTypeface(gl.o());
            dp8Var2.getDrawable().K = true;
            int M = gl.M(8.0f);
            int o2 = yn2.o(-1, 120);
            dp8Var2.setBackground(etb.i0(M, M, M, M, 0, o2, o2));
            addView(dp8Var2);
            paint.setColor(etb.v0(etb.Fi, atbVar));
            this.b = true;
            this.c = atbVar;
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
        dp8 dp8Var = this.f;
        if (z && dp8Var.c.h()) {
            dp8Var.a();
        }
        dp8Var.c(str, z, true);
        ep8 ep8Var = this.w;
        ep8Var.setContentDescription(str);
        if (!this.L) {
            ep8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        dp8 dp8Var = this.h;
        dp8Var.c(charSequence, z2, true);
        dp8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new me0(this, (byte) 10));
        this.x.addListener(new ua8(this, (byte) 18));
        this.x.setDuration(250L);
        this.x.setInterpolator(q53.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        iz2 iz2Var = this.J;
        dp8 dp8Var = this.h;
        if (iz2Var != null) {
            hz2 hz2Var = iz2Var.a;
            if (hz2Var.h == 0) {
                M = 0;
            } else {
                M = gl.M(11.0f) + hz2Var.s;
            }
            lm lmVar = this.M;
            lmVar.e(false, ((M * 0.85f) + gl.M(3.0f)) / 2.0f);
            float e = (dp8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + gl.M(3.0f);
            lm lmVar2 = this.N;
            lmVar2.e(false, e);
            dp8Var.setTranslationX(-lmVar.c);
            this.J.setTranslationX(lmVar2.c - lmVar.c);
        } else if (dp8Var != null) {
            dp8Var.setTranslationX(0.0f);
        }
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        atb atbVar = this.c;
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
                sp8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, sp8.d().e());
            } else {
                if (z) {
                    paint.setColor(etb.v0(etb.Fi, atbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = r11.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            te1 te1Var = this.E;
            te1Var.f = measuredWidth;
            te1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(etb.v0(etb.Fi, atbVar));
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
        dp8 dp8Var = this.h;
        dp8Var.setAlpha(f);
        dp8Var.setTranslationY((1.0f - this.s) * gl.M(12.0f));
        ep8 ep8Var = this.w;
        ep8Var.setAlpha(1.0f - this.s);
        ep8Var.setTranslationY((-gl.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        ep8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        dp8Var.setVisibility(i2);
        invalidate();
    }

    public w69 getIconView() {
        return this.G;
    }

    public hn getTextView() {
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
        w69 w69Var = this.G;
        w69Var.f(i, 24, 24, null);
        te1 te1Var = this.E;
        te1Var.g = 2.0f;
        te1Var.p = new bj8(this, (byte) 5);
        invalidate();
        w69Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new ws7(this, (byte) 15));
            this.R.addListener(new eh4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(q53.h);
            this.R.start();
        }
    }

    public fp8(atb atbVar, Context context, boolean z) {
        this(gl.M(8.0f), atbVar, context, z);
    }
}
