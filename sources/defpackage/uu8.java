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
public class uu8 extends FrameLayout implements jh6 {
    public ValueAnimator H;
    Path I;
    public final vf1 J;
    public boolean K;
    public final lc9 L;
    public boolean M;
    public boolean N;
    public b03 O;
    public boolean P;
    public boolean Q;
    public final sn R;
    public final sn S;
    public yj2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final ule c;
    public float d;
    public boolean e;
    public long f;
    public final ru8 h;
    public final su8 n;
    public final su8 r;
    public final int s;
    public boolean w;
    public float x;
    public final tu8 y;

    public uu8(int i, ule uleVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new ru8(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new sn(this);
        this.S = new sn(this);
        this.U = 0.0f;
        this.s = i;
        vf1 vf1Var = new vf1();
        this.J = vf1Var;
        vf1Var.n = 1.2f;
        vf1Var.k = false;
        vf1Var.m = 4.0f;
        LinearLayout j = y69.j(context, 0);
        su8 su8Var = new su8(this, context, (byte) 0);
        this.n = su8Var;
        su8Var.b(0.35f, 350L, i63.h);
        su8Var.setGravity(17);
        su8Var.setTextColor(-1);
        su8Var.setTextSize(nm.M(14.0f));
        su8Var.setTypeface(nm.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        tu8 tu8Var = new tu8(this, context);
        this.y = tu8Var;
        tu8Var.addView(j, euh.e(-2, -2, 17));
        int p = so2.p(-1, 120);
        tu8Var.setBackground(yle.h0(i, i, i, i, 0, p, p));
        j.addView(su8Var, euh.r(-2, -2, 16));
        j.addView((View) imageView, euh.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(tu8Var);
        setOutlineProvider(uif.b);
        setClipToOutline(true);
        u0i.b(this, 0.02f, 1.2f);
        if (z) {
            su8 su8Var2 = new su8(this, context, (byte) 1);
            this.r = su8Var2;
            su8Var2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
            su8Var2.setGravity(17);
            ane.U(su8Var2, yle.Bi, uleVar);
            su8Var2.setTextSize(nm.M(14.0f));
            su8Var2.setTypeface(nm.o());
            su8Var2.getDrawable().K = true;
            int M = nm.M(8.0f);
            int p2 = so2.p(-1, 120);
            su8Var2.setBackground(yle.h0(M, M, M, M, 0, p2, p2));
            addView(su8Var2);
            paint.setColor(yle.u0(yle.xi, uleVar));
            this.b = true;
            this.c = uleVar;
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
        su8 su8Var = this.n;
        if (z && su8Var.c.h()) {
            su8Var.a();
        }
        su8Var.c(str, z, true);
        tu8 tu8Var = this.y;
        tu8Var.setContentDescription(str);
        if (!this.Q) {
            tu8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        su8 su8Var = this.r;
        su8Var.c(charSequence, z2, true);
        su8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new bg0(this, (byte) 9));
        this.H.addListener(new my7(this, (byte) 28));
        this.H.setDuration(250L);
        this.H.setInterpolator(i63.f);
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
        b03 b03Var = this.O;
        su8 su8Var = this.r;
        if (b03Var != null) {
            a03 a03Var = b03Var.a;
            if (a03Var.g == 0) {
                M = 0;
            } else {
                M = nm.M(11.0f) + a03Var.r;
            }
            sn snVar = this.R;
            snVar.f(false, ((M * 0.85f) + nm.M(3.0f)) / 2.0f);
            float e = (su8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + nm.M(3.0f);
            sn snVar2 = this.S;
            snVar2.f(false, e);
            su8Var.setTranslationX(-snVar.c);
            this.O.setTranslationX(snVar2.c - snVar.c);
        } else if (su8Var != null) {
            su8Var.setTranslationX(0.0f);
        }
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = z21.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        ule uleVar = this.c;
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
            hv8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, hv8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(yle.u0(yle.xi, uleVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        vf1 vf1Var = this.J;
        if (!z3) {
            vf1Var.f = getMeasuredWidth();
            vf1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            ej2 e2 = ej2.e();
            if (!z3 && vf1Var.g < f) {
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
                paint.setColor(yle.u0(yle.xi, uleVar));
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
        su8 su8Var = this.r;
        su8Var.setAlpha(f);
        su8Var.setTranslationY((1.0f - this.x) * nm.M(12.0f));
        tu8 tu8Var = this.y;
        tu8Var.setAlpha(1.0f - this.x);
        tu8Var.setTranslationY((-nm.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        tu8Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        su8Var.setVisibility(i2);
        invalidate();
    }

    public lc9 getIconView() {
        return this.L;
    }

    public vo getTextView() {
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
        lc9 lc9Var = this.L;
        lc9Var.f(i, 24, 24, null);
        ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        vf1 vf1Var = this.J;
        vf1Var.g = 2.0f;
        vf1Var.p = new ru8(this, (byte) 1);
        invalidate();
        lc9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new na6(this, (byte) 25));
            this.W.addListener(new wl4(this, z, (byte) 23));
            this.W.setDuration(320L);
            this.W.setInterpolator(i63.h);
            this.W.start();
        }
    }

    public uu8(ule uleVar, Context context, boolean z) {
        this(nm.M(8.0f), uleVar, context, z);
    }
}
