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
public class rm8 extends FrameLayout implements ob6 {
    public final he1 E;
    public boolean F;
    public final m49 G;
    public boolean H;
    public boolean I;
    public ny2 J;
    public boolean K;
    public boolean L;
    public final lm M;
    public final lm N;
    public li2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final kqb c;
    public float d;
    public boolean e;
    public final pm8 f;
    public final pm8 h;
    public final int n;
    public boolean r;
    public float s;
    public final qm8 w;
    public ValueAnimator x;
    Path y;

    public rm8(int i, kqb kqbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new lm(this);
        this.N = new lm(this);
        this.P = 0.0f;
        this.n = i;
        he1 he1Var = new he1();
        this.E = he1Var;
        he1Var.n = 1.2f;
        he1Var.k = false;
        he1Var.m = 4.0f;
        LinearLayout j = ck9.j(context, 0);
        pm8 pm8Var = new pm8(this, context, (byte) 0);
        this.f = pm8Var;
        pm8Var.b(0.35f, 350L, t43.h);
        pm8Var.setGravity(17);
        pm8Var.setTextColor(-1);
        pm8Var.setTextSize(gl.M(14.0f));
        pm8Var.setTypeface(gl.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        qm8 qm8Var = new qm8(this, context);
        this.w = qm8Var;
        qm8Var.addView(j, que.e(-2, -2, 17));
        int o = en2.o(-1, 120);
        qm8Var.setBackground(pqb.i0(i, i, i, i, 0, o, o));
        j.addView(pm8Var, que.r(-2, -2, 16));
        j.addView((View) imageView, que.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(qm8Var);
        setOutlineProvider(pkc.b);
        setClipToOutline(true);
        g1f.b(this, 0.02f, 1.2f);
        if (z) {
            pm8 pm8Var2 = new pm8(this, context, (byte) 1);
            this.h = pm8Var2;
            pm8Var2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            pm8Var2.setGravity(17);
            nrb.U(pm8Var2, pqb.Ji, kqbVar);
            pm8Var2.setTextSize(gl.M(14.0f));
            pm8Var2.setTypeface(gl.o());
            pm8Var2.getDrawable().K = true;
            int M = gl.M(8.0f);
            int o2 = en2.o(-1, 120);
            pm8Var2.setBackground(pqb.i0(M, M, M, M, 0, o2, o2));
            addView(pm8Var2);
            paint.setColor(pqb.v0(pqb.Fi, kqbVar));
            this.b = true;
            this.c = kqbVar;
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
        pm8 pm8Var = this.f;
        if (z && pm8Var.c.h()) {
            pm8Var.a();
        }
        pm8Var.c(str, z, true);
        qm8 qm8Var = this.w;
        qm8Var.setContentDescription(str);
        if (!this.L) {
            qm8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        pm8 pm8Var = this.h;
        pm8Var.c(charSequence, z2, true);
        pm8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new ce0(this, (byte) 10));
        this.x.addListener(new la8(this, (byte) 16));
        this.x.setDuration(250L);
        this.x.setInterpolator(t43.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        ny2 ny2Var = this.J;
        pm8 pm8Var = this.h;
        if (ny2Var != null) {
            my2 my2Var = ny2Var.a;
            if (my2Var.h == 0) {
                M = 0;
            } else {
                M = gl.M(11.0f) + my2Var.s;
            }
            lm lmVar = this.M;
            lmVar.e(false, ((M * 0.85f) + gl.M(3.0f)) / 2.0f);
            float e = (pm8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + gl.M(3.0f);
            lm lmVar2 = this.N;
            lmVar2.e(false, e);
            pm8Var.setTranslationX(-lmVar.c);
            this.J.setTranslationX(lmVar2.c - lmVar.c);
        } else if (pm8Var != null) {
            pm8Var.setTranslationX(0.0f);
        }
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        kqb kqbVar = this.c;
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
                en8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, en8.d().e());
            } else {
                if (z) {
                    paint.setColor(pqb.v0(pqb.Fi, kqbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = g11.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            he1 he1Var = this.E;
            he1Var.f = measuredWidth;
            he1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(pqb.v0(pqb.Fi, kqbVar));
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
        pm8 pm8Var = this.h;
        pm8Var.setAlpha(f);
        pm8Var.setTranslationY((1.0f - this.s) * gl.M(12.0f));
        qm8 qm8Var = this.w;
        qm8Var.setAlpha(1.0f - this.s);
        qm8Var.setTranslationY((-gl.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        qm8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        pm8Var.setVisibility(i2);
        invalidate();
    }

    public m49 getIconView() {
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
        m49 m49Var = this.G;
        m49Var.f(i, 24, 24, null);
        he1 he1Var = this.E;
        he1Var.g = 2.0f;
        he1Var.p = new om8(this, (byte) 0);
        invalidate();
        m49Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new i08(this, (byte) 11));
            this.R.addListener(new dg4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(t43.h);
            this.R.start();
        }
    }

    public rm8(kqb kqbVar, Context context, boolean z) {
        this(gl.M(8.0f), kqbVar, context, z);
    }
}
