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
public class ps8 extends FrameLayout implements fg6 {
    public final qf1 E;
    public boolean F;
    public final la9 G;
    public boolean H;
    public boolean I;
    public l03 J;
    public boolean K;
    public boolean L;
    public final gn M;
    public final gn N;
    public bk2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final iwb c;
    public float d;
    public boolean e;
    public final ns8 f;
    public final ns8 h;
    public final int n;
    public boolean r;
    public float s;
    public final os8 w;
    public ValueAnimator x;
    Path y;

    public ps8(int i, iwb iwbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new gn(this);
        this.N = new gn(this);
        this.P = 0.0f;
        this.n = i;
        qf1 qf1Var = new qf1();
        this.E = qf1Var;
        qf1Var.n = 1.2f;
        qf1Var.k = false;
        qf1Var.m = 4.0f;
        LinearLayout j = op9.j(context, 0);
        ns8 ns8Var = new ns8(this, context, (byte) 0);
        this.f = ns8Var;
        ns8Var.b(0.35f, 350L, t63.h);
        ns8Var.setGravity(17);
        ns8Var.setTextColor(-1);
        ns8Var.setTextSize(bm.M(14.0f));
        ns8Var.setTypeface(bm.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        os8 os8Var = new os8(this, context);
        this.w = os8Var;
        os8Var.addView(j, k1f.e(-2, -2, 17));
        int o = vo2.o(-1, 120);
        os8Var.setBackground(nwb.i0(i, i, i, i, 0, o, o));
        j.addView(ns8Var, k1f.r(-2, -2, 16));
        j.addView((View) imageView, k1f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(os8Var);
        setOutlineProvider(qqc.b);
        setClipToOutline(true);
        w7f.b(this, 0.02f, 1.2f);
        if (z) {
            ns8 ns8Var2 = new ns8(this, context, (byte) 1);
            this.h = ns8Var2;
            ns8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            ns8Var2.setGravity(17);
            lxb.U(ns8Var2, nwb.Hi, iwbVar);
            ns8Var2.setTextSize(bm.M(14.0f));
            ns8Var2.setTypeface(bm.o());
            ns8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int o2 = vo2.o(-1, 120);
            ns8Var2.setBackground(nwb.i0(M, M, M, M, 0, o2, o2));
            addView(ns8Var2);
            paint.setColor(nwb.w0(nwb.Di, iwbVar));
            this.b = true;
            this.c = iwbVar;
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
        ns8 ns8Var = this.f;
        if (z && ns8Var.c.h()) {
            ns8Var.a();
        }
        ns8Var.c(str, z, true);
        os8 os8Var = this.w;
        os8Var.setContentDescription(str);
        if (!this.L) {
            os8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        ns8 ns8Var = this.h;
        ns8Var.c(charSequence, z2, true);
        ns8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new kf0(this, (byte) 10));
        this.x.addListener(new v48(this, (byte) 24));
        this.x.setDuration(250L);
        this.x.setInterpolator(t63.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        l03 l03Var = this.J;
        ns8 ns8Var = this.h;
        if (l03Var != null) {
            k03 k03Var = l03Var.a;
            if (k03Var.h == 0) {
                M = 0;
            } else {
                M = bm.M(11.0f) + k03Var.s;
            }
            gn gnVar = this.M;
            gnVar.e(false, ((M * 0.85f) + bm.M(3.0f)) / 2.0f);
            float e = (ns8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.N;
            gnVar2.e(false, e);
            ns8Var.setTranslationX(-gnVar.c);
            this.J.setTranslationX(gnVar2.c - gnVar.c);
        } else if (ns8Var != null) {
            ns8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        iwb iwbVar = this.c;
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
                ct8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, ct8.d().e());
            } else {
                if (z) {
                    paint.setColor(nwb.w0(nwb.Di, iwbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = o21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            qf1 qf1Var = this.E;
            qf1Var.f = measuredWidth;
            qf1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(nwb.w0(nwb.Di, iwbVar));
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
        ns8 ns8Var = this.h;
        ns8Var.setAlpha(f);
        ns8Var.setTranslationY((1.0f - this.s) * bm.M(12.0f));
        os8 os8Var = this.w;
        os8Var.setAlpha(1.0f - this.s);
        os8Var.setTranslationY((-bm.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        os8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        ns8Var.setVisibility(i2);
        invalidate();
    }

    public la9 getIconView() {
        return this.G;
    }

    public io getTextView() {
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
        la9 la9Var = this.G;
        la9Var.f(i, 24, 24, null);
        qf1 qf1Var = this.E;
        qf1Var.g = 2.0f;
        qf1Var.p = new mk8(this, (byte) 13);
        invalidate();
        la9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new oe6(this, (byte) 23));
            this.R.addListener(new si4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(t63.h);
            this.R.start();
        }
    }

    public ps8(iwb iwbVar, Context context, boolean z) {
        this(bm.M(8.0f), iwbVar, context, z);
    }
}
