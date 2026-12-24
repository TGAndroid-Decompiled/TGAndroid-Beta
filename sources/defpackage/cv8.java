package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public class cv8 extends FrameLayout implements rh6 {
    public ValueAnimator E;
    Path F;
    public final qf1 G;
    public boolean H;
    public final fd9 I;
    public boolean J;
    public boolean K;
    public s03 L;
    public boolean M;
    public boolean N;
    public final gn O;
    public final gn P;
    public nk2 Q;
    public float R;
    public boolean S;
    public ValueAnimator T;
    public final Paint a;
    public final boolean b;
    public final k0c c;
    public float d;
    public boolean e;
    public long f;
    public final zu8 h;
    public final av8 n;
    public final av8 r;
    public final int s;
    public boolean w;
    public float x;
    public final bv8 y;

    public cv8(int i, k0c k0cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new zu8(this, (byte) 0);
        this.F = new Path();
        this.M = true;
        this.O = new gn(this);
        this.P = new gn(this);
        this.R = 0.0f;
        this.s = i;
        qf1 qf1Var = new qf1();
        this.G = qf1Var;
        qf1Var.n = 1.2f;
        qf1Var.k = false;
        qf1Var.m = 4.0f;
        LinearLayout i2 = nu9.i(context, 0);
        av8 av8Var = new av8(this, context, (byte) 0);
        this.n = av8Var;
        av8Var.b(0.35f, 350L, a73.h);
        av8Var.setGravity(17);
        av8Var.setTextColor(-1);
        av8Var.setTextSize(bm.M(14.0f));
        av8Var.setTypeface(bm.o());
        ?? imageView = new ImageView(context);
        this.I = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        bv8 bv8Var = new bv8(this, context);
        this.y = bv8Var;
        bv8Var.addView(i2, n6f.e(-2, -2, 17));
        int p = fp2.p(-1, 120);
        bv8Var.setBackground(p0c.h0(i, i, i, i, 0, p, p));
        i2.addView(av8Var, n6f.r(-2, -2, 16));
        i2.addView((View) imageView, n6f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(bv8Var);
        setOutlineProvider(svc.b);
        setClipToOutline(true);
        bdf.b(this, 0.02f, 1.2f);
        if (z) {
            av8 av8Var2 = new av8(this, context, (byte) 1);
            this.r = av8Var2;
            av8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            av8Var2.setGravity(17);
            r1c.U(av8Var2, p0c.Bi, k0cVar);
            av8Var2.setTextSize(bm.M(14.0f));
            av8Var2.setTypeface(bm.o());
            av8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int p2 = fp2.p(-1, 120);
            av8Var2.setBackground(p0c.h0(M, M, M, M, 0, p2, p2));
            addView(av8Var2);
            paint.setColor(p0c.u0(p0c.xi, k0cVar));
            this.b = true;
            this.c = k0cVar;
            e();
        }
    }

    @Override
    public final boolean a() {
        return this.S;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.J && z) {
            z = true;
        }
        this.J = true;
        av8 av8Var = this.n;
        if (z && av8Var.c.h()) {
            av8Var.a();
        }
        av8Var.c(str, z, true);
        bv8 bv8Var = this.y;
        bv8Var.setContentDescription(str);
        if (!this.N) {
            bv8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.H = z;
        av8 av8Var = this.r;
        av8Var.c(charSequence, z2, true);
        av8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.E.cancel();
        }
        float f = 0.0f;
        if (!z) {
            if (this.w) {
                f = 1.0f;
            }
            this.x = f;
            e();
            return;
        }
        float f2 = this.x;
        if (this.w) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 9));
        this.E.addListener(new t58(this, (byte) 25));
        this.E.setDuration(250L);
        this.E.setInterpolator(a73.f);
        this.E.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        long j;
        long min;
        int i;
        int M;
        s03 s03Var = this.L;
        av8 av8Var = this.r;
        if (s03Var != null) {
            r03 r03Var = s03Var.a;
            if (r03Var.g == 0) {
                M = 0;
            } else {
                M = bm.M(11.0f) + r03Var.r;
            }
            gn gnVar = this.O;
            gnVar.f(false, ((M * 0.85f) + bm.M(3.0f)) / 2.0f);
            float e = (av8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.P;
            gnVar2.f(false, e);
            av8Var.setTranslationX(-gnVar.c);
            this.L.setTranslationX(gnVar2.c - gnVar.c);
        } else if (av8Var != null) {
            av8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = l21.a;
        boolean z3 = this.K;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.H) || (!this.M && z3)) {
            z = false;
        } else {
            z = true;
        }
        k0c k0cVar = this.c;
        boolean z4 = this.b;
        int i3 = this.s;
        Paint paint = this.a;
        if (i2 == 0 && this.H) {
            f = 1.0f;
            j = 0;
        } else if (this.M) {
            j = 0;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.f;
            if (j2 == 0) {
                f = 1.0f;
                min = 0;
            } else {
                f = 1.0f;
                min = Math.min(uptimeMillis - j2, 100L);
            }
            this.f = uptimeMillis;
            float f2 = (((float) min) * 0.96f) / 1000.0f;
            boolean z5 = this.e;
            float f3 = this.d;
            if (z5) {
                float f4 = f3 + f2;
                this.d = f4;
                if (f4 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f5 = f3 - f2;
                this.d = f5;
                if (f5 < f) {
                    this.e = true;
                }
            }
            pv8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, pv8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(p0c.u0(p0c.xi, k0cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        qf1 qf1Var = this.G;
        if (!z3) {
            qf1Var.f = getMeasuredWidth();
            qf1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            tj2 e2 = tj2.e();
            if (!z3 && qf1Var.g < f) {
                i = 30;
            } else {
                i = 15;
            }
            e2.c(i, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.H) {
            if (z4) {
                paint.setColor(p0c.u0(p0c.xi, k0cVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.F.rewind();
                this.F.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.F);
                float f8 = i3;
                canvas.drawRoundRect(rectF, f8, f8, paint);
                canvas.restore();
            } else {
                float f9 = i3;
                canvas.drawRoundRect(rectF, f9, f9, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i;
        float f = this.x;
        av8 av8Var = this.r;
        av8Var.setAlpha(f);
        av8Var.setTranslationY((1.0f - this.x) * bm.M(12.0f));
        bv8 bv8Var = this.y;
        bv8Var.setAlpha(1.0f - this.x);
        bv8Var.setTranslationY((-bm.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        bv8Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        av8Var.setVisibility(i2);
        invalidate();
    }

    public fd9 getIconView() {
        return this.I;
    }

    public jo getTextView() {
        return this.n;
    }

    @Override
    public final boolean isEnabled() {
        return this.y.isEnabled();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.y.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setIcon(int i) {
        boolean z;
        fd9 fd9Var = this.I;
        fd9Var.f(i, 24, 24, null);
        cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.c0 = z;
        qf1 qf1Var = this.G;
        qf1Var.g = 2.0f;
        qf1Var.p = new zu8(this, (byte) 1);
        invalidate();
        fd9Var.setVisibility(0);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        if (this.S != z) {
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            float f2 = this.R;
            this.S = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new hg6(this, (byte) 22));
            this.T.addListener(new xk4((byte) 23, this, z));
            this.T.setDuration(320L);
            this.T.setInterpolator(a73.h);
            this.T.start();
        }
    }

    public cv8(k0c k0cVar, Context context, boolean z) {
        this(bm.M(8.0f), k0cVar, context, z);
    }
}
