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
public class n19 extends FrameLayout implements ln6 {
    public ValueAnimator H;
    Path I;
    public final dh1 J;
    public boolean K;
    public final tj9 L;
    public boolean M;
    public boolean N;
    public u23 O;
    public boolean P;
    public boolean Q;
    public final go R;
    public final go S;
    public lm2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final krd c;
    public float d;
    public boolean e;
    public long f;
    public final k19 h;
    public final l19 n;
    public final l19 r;
    public final int s;
    public boolean w;
    public float x;
    public final m19 y;

    public n19(int i, krd krdVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new k19(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new go(this);
        this.S = new go(this);
        this.U = 0.0f;
        this.s = i;
        dh1 dh1Var = new dh1();
        this.J = dh1Var;
        dh1Var.n = 1.2f;
        dh1Var.k = false;
        dh1Var.m = 4.0f;
        LinearLayout j = de9.j(context, 0);
        l19 l19Var = new l19(this, context, (byte) 0);
        this.n = l19Var;
        l19Var.b(0.35f, 350L, d93.h);
        l19Var.setGravity(17);
        l19Var.setTextColor(-1);
        l19Var.setTextSize(an.M(14.0f));
        l19Var.setTypeface(an.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        m19 m19Var = new m19(this, context);
        this.y = m19Var;
        m19Var.addView(j, tzg.e(-2, -2, 17));
        int p = gr2.p(-1, 120);
        m19Var.setBackground(ord.h0(i, i, i, i, 0, p, p));
        j.addView(l19Var, tzg.r(-2, -2, 16));
        j.addView((View) imageView, tzg.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(m19Var);
        setOutlineProvider(joe.b);
        setClipToOutline(true);
        m6h.b(this, 0.02f, 1.2f);
        if (z) {
            l19 l19Var2 = new l19(this, context, (byte) 1);
            this.r = l19Var2;
            l19Var2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
            l19Var2.setGravity(17);
            qsd.U(l19Var2, ord.Bi, krdVar);
            l19Var2.setTextSize(an.M(14.0f));
            l19Var2.setTypeface(an.o());
            l19Var2.getDrawable().K = true;
            int M = an.M(8.0f);
            int p2 = gr2.p(-1, 120);
            l19Var2.setBackground(ord.h0(M, M, M, M, 0, p2, p2));
            addView(l19Var2);
            paint.setColor(ord.u0(ord.xi, krdVar));
            this.b = true;
            this.c = krdVar;
            e();
        }
    }

    @Override
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        l19 l19Var = this.n;
        if (z && l19Var.c.h()) {
            l19Var.a();
        }
        l19Var.c(str, z, true);
        m19 m19Var = this.y;
        m19Var.setContentDescription(str);
        if (!this.Q) {
            m19Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        l19 l19Var = this.r;
        l19Var.c(charSequence, z2, true);
        l19Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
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
        this.H = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 9));
        this.H.addListener(new j58(this, (byte) 27));
        this.H.setDuration(250L);
        this.H.setInterpolator(d93.f);
        this.H.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        long j;
        long min;
        int i;
        int M;
        u23 u23Var = this.O;
        l19 l19Var = this.r;
        if (u23Var != null) {
            t23 t23Var = u23Var.a;
            if (t23Var.g == 0) {
                M = 0;
            } else {
                M = an.M(11.0f) + t23Var.r;
            }
            go goVar = this.R;
            goVar.f(false, ((M * 0.85f) + an.M(3.0f)) / 2.0f);
            float e = (l19Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + an.M(3.0f);
            go goVar2 = this.S;
            goVar2.f(false, e);
            l19Var.setTranslationX(-goVar.c);
            this.O.setTranslationX(goVar2.c - goVar.c);
        } else if (l19Var != null) {
            l19Var.setTranslationX(0.0f);
        }
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = a41.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        krd krdVar = this.c;
        boolean z4 = this.b;
        int i3 = this.s;
        Paint paint = this.a;
        if (i2 == 0 && this.K) {
            f = 1.0f;
            j = 0;
        } else if (this.P) {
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
            a29.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, a29.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(ord.u0(ord.xi, krdVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        dh1 dh1Var = this.J;
        if (!z3) {
            dh1Var.f = getMeasuredWidth();
            dh1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            ql2 e2 = ql2.e();
            if (!z3 && dh1Var.g < f) {
                i = 30;
            } else {
                i = 15;
            }
            e2.c(i, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(ord.u0(ord.xi, krdVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.I.rewind();
                this.I.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.I);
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
        l19 l19Var = this.r;
        l19Var.setAlpha(f);
        l19Var.setTranslationY((1.0f - this.x) * an.M(12.0f));
        m19 m19Var = this.y;
        m19Var.setAlpha(1.0f - this.x);
        m19Var.setTranslationY((-an.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        m19Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        l19Var.setVisibility(i2);
        invalidate();
    }

    public tj9 getIconView() {
        return this.L;
    }

    public ip getTextView() {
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
        this.N = z;
        invalidate();
    }

    public void setIcon(int i) {
        boolean z;
        tj9 tj9Var = this.L;
        tj9Var.f(i, 24, 24, null);
        qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        dh1 dh1Var = this.J;
        dh1Var.g = 2.0f;
        dh1Var.p = new k19(this, (byte) 1);
        invalidate();
        tj9Var.setVisibility(0);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        if (this.V != z) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.W = null;
            }
            float f2 = this.U;
            this.V = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new lg6(this, (byte) 25));
            this.W.addListener(new pp4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(d93.h);
            this.W.start();
        }
    }

    public n19(krd krdVar, Context context, boolean z) {
        this(an.M(8.0f), krdVar, context, z);
    }
}
