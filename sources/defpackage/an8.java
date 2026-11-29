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
public class an8 extends FrameLayout implements jc6 {
    public final ff1 E;
    public boolean F;
    public final t49 G;
    public boolean H;
    public boolean I;
    public kz2 J;
    public boolean K;
    public boolean L;
    public final mn M;
    public final mn N;
    public kj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final wqb c;
    public float d;
    public boolean e;
    public final ym8 f;
    public final ym8 h;
    public final int n;
    public boolean r;
    public float s;
    public final zm8 w;
    public ValueAnimator x;
    Path y;

    public an8(int i, wqb wqbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new mn(this);
        this.N = new mn(this);
        this.P = 0.0f;
        this.n = i;
        ff1 ff1Var = new ff1();
        this.E = ff1Var;
        ff1Var.n = 1.2f;
        ff1Var.k = false;
        ff1Var.m = 4.0f;
        LinearLayout j = mk9.j(context, 0);
        ym8 ym8Var = new ym8(this, context, (byte) 0);
        this.f = ym8Var;
        ym8Var.b(0.35f, 350L, r53.h);
        ym8Var.setGravity(17);
        ym8Var.setTextColor(-1);
        ym8Var.setTextSize(hm.L(14.0f));
        ym8Var.setTypeface(hm.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        zm8 zm8Var = new zm8(this, context);
        this.w = zm8Var;
        zm8Var.addView(j, dve.e(-2, -2, 17));
        int p = co2.p(-1, 120);
        zm8Var.setBackground(brb.i0(i, i, i, i, 0, p, p));
        j.addView(ym8Var, dve.r(-2, -2, 16));
        j.addView((View) imageView, dve.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(zm8Var);
        setOutlineProvider(blc.b);
        setClipToOutline(true);
        s1f.b(this, 0.02f, 1.2f);
        if (z) {
            ym8 ym8Var2 = new ym8(this, context, (byte) 1);
            this.h = ym8Var2;
            ym8Var2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
            ym8Var2.setGravity(17);
            asb.U(ym8Var2, brb.Ji, wqbVar);
            ym8Var2.setTextSize(hm.L(14.0f));
            ym8Var2.setTypeface(hm.o());
            ym8Var2.getDrawable().K = true;
            int L = hm.L(8.0f);
            int p2 = co2.p(-1, 120);
            ym8Var2.setBackground(brb.i0(L, L, L, L, 0, p2, p2));
            addView(ym8Var2);
            paint.setColor(brb.v0(brb.Fi, wqbVar));
            this.b = true;
            this.c = wqbVar;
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
        ym8 ym8Var = this.f;
        if (z && ym8Var.c.h()) {
            ym8Var.a();
        }
        ym8Var.c(str, z, true);
        zm8 zm8Var = this.w;
        zm8Var.setContentDescription(str);
        if (!this.L) {
            zm8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        ym8 ym8Var = this.h;
        ym8Var.c(charSequence, z2, true);
        ym8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new cf0(this, (byte) 10));
        this.x.addListener(new t88(this, (byte) 18));
        this.x.setDuration(250L);
        this.x.setInterpolator(r53.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int L;
        kz2 kz2Var = this.J;
        ym8 ym8Var = this.h;
        if (kz2Var != null) {
            jz2 jz2Var = kz2Var.a;
            if (jz2Var.h == 0) {
                L = 0;
            } else {
                L = hm.L(11.0f) + jz2Var.s;
            }
            mn mnVar = this.M;
            mnVar.e(false, ((L * 0.85f) + hm.L(3.0f)) / 2.0f);
            float e = (ym8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + hm.L(3.0f);
            mn mnVar2 = this.N;
            mnVar2.e(false, e);
            ym8Var.setTranslationX(-mnVar.c);
            this.J.setTranslationX(mnVar2.c - mnVar.c);
        } else if (ym8Var != null) {
            ym8Var.setTranslationX(0.0f);
        }
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        wqb wqbVar = this.c;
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
                nn8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, nn8.d().e());
            } else {
                if (z) {
                    paint.setColor(brb.v0(brb.Fi, wqbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = f21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            ff1 ff1Var = this.E;
            ff1Var.f = measuredWidth;
            ff1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(brb.v0(brb.Fi, wqbVar));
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
        ym8 ym8Var = this.h;
        ym8Var.setAlpha(f);
        ym8Var.setTranslationY((1.0f - this.s) * hm.L(12.0f));
        zm8 zm8Var = this.w;
        zm8Var.setAlpha(1.0f - this.s);
        zm8Var.setTranslationY((-hm.L(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        zm8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        ym8Var.setVisibility(i2);
        invalidate();
    }

    public t49 getIconView() {
        return this.G;
    }

    public jo getTextView() {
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
        t49 t49Var = this.G;
        t49Var.f(i, 24, 24, null);
        ff1 ff1Var = this.E;
        ff1Var.g = 2.0f;
        ff1Var.p = new aj8(this, (byte) 2);
        invalidate();
        t49Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new fx7(this, (byte) 13));
            this.R.addListener(new kg4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(r53.h);
            this.R.start();
        }
    }

    public an8(wqb wqbVar, Context context, boolean z) {
        this(hm.L(8.0f), wqbVar, context, z);
    }
}
