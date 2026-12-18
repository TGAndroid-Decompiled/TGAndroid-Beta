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
public class d09 extends FrameLayout implements jm6 {
    public ValueAnimator H;
    Path I;
    public final lg1 J;
    public boolean K;
    public final ei9 L;
    public boolean M;
    public boolean N;
    public a23 O;
    public boolean P;
    public boolean Q;
    public final hn R;
    public final hn S;
    public ql2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final f6c c;
    public float d;
    public boolean e;
    public long f;
    public final a09 h;
    public final b09 n;
    public final b09 r;
    public final int s;
    public boolean w;
    public float x;
    public final c09 y;

    public d09(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new a09(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new hn(this);
        this.S = new hn(this);
        this.U = 0.0f;
        this.s = i;
        lg1 lg1Var = new lg1();
        this.J = lg1Var;
        lg1Var.n = 1.2f;
        lg1Var.k = false;
        lg1Var.m = 4.0f;
        LinearLayout k = le9.k(context, 0);
        b09 b09Var = new b09(this, context, (byte) 0);
        this.n = b09Var;
        b09Var.b(0.35f, 350L, i83.h);
        b09Var.setGravity(17);
        b09Var.setTextColor(-1);
        b09Var.setTextSize(cm.M(14.0f));
        b09Var.setTypeface(cm.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        c09 c09Var = new c09(this, context);
        this.y = c09Var;
        c09Var.addView(k, zdf.e(-2, -2, 17));
        int o = lq2.o(-1, 120);
        c09Var.setBackground(j6c.g0(i, i, i, i, 0, o, o));
        k.addView(b09Var, zdf.r(-2, -2, 16));
        k.addView((View) imageView, zdf.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(c09Var);
        setOutlineProvider(t2d.b);
        setClipToOutline(true);
        nkf.b(this, 0.02f, 1.2f);
        if (z) {
            b09 b09Var2 = new b09(this, context, (byte) 1);
            this.r = b09Var2;
            b09Var2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
            b09Var2.setGravity(17);
            m7c.U(b09Var2, j6c.Bi, f6cVar);
            b09Var2.setTextSize(cm.M(14.0f));
            b09Var2.setTypeface(cm.o());
            b09Var2.getDrawable().K = true;
            int M = cm.M(8.0f);
            int o2 = lq2.o(-1, 120);
            b09Var2.setBackground(j6c.g0(M, M, M, M, 0, o2, o2));
            addView(b09Var2);
            paint.setColor(j6c.u0(j6c.xi, f6cVar));
            this.b = true;
            this.c = f6cVar;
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
        b09 b09Var = this.n;
        if (z && b09Var.c.h()) {
            b09Var.a();
        }
        b09Var.c(str, z, true);
        c09 c09Var = this.y;
        c09Var.setContentDescription(str);
        if (!this.Q) {
            c09Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        b09 b09Var = this.r;
        b09Var.c(charSequence, z2, true);
        b09Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new wf0(this, (byte) 9));
        this.H.addListener(new ra8(this, (byte) 25));
        this.H.setDuration(250L);
        this.H.setInterpolator(i83.f);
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
        a23 a23Var = this.O;
        b09 b09Var = this.r;
        if (a23Var != null) {
            z13 z13Var = a23Var.a;
            if (z13Var.g == 0) {
                M = 0;
            } else {
                M = cm.M(11.0f) + z13Var.r;
            }
            hn hnVar = this.R;
            hnVar.e(false, ((M * 0.85f) + cm.M(3.0f)) / 2.0f);
            float e = (b09Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + cm.M(3.0f);
            hn hnVar2 = this.S;
            hnVar2.e(false, e);
            b09Var.setTranslationX(-hnVar.c);
            this.O.setTranslationX(hnVar2.c - hnVar.c);
        } else if (b09Var != null) {
            b09Var.setTranslationX(0.0f);
        }
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = g31.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        f6c f6cVar = this.c;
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
            q09.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, q09.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(j6c.u0(j6c.xi, f6cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        lg1 lg1Var = this.J;
        if (!z3) {
            lg1Var.f = getMeasuredWidth();
            lg1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            wk2 e2 = wk2.e();
            if (!z3 && lg1Var.g < f) {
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
                paint.setColor(j6c.u0(j6c.xi, f6cVar));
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
        b09 b09Var = this.r;
        b09Var.setAlpha(f);
        b09Var.setTranslationY((1.0f - this.x) * cm.M(12.0f));
        c09 c09Var = this.y;
        c09Var.setAlpha(1.0f - this.x);
        c09Var.setTranslationY((-cm.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        c09Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        b09Var.setVisibility(i2);
        invalidate();
    }

    public ei9 getIconView() {
        return this.L;
    }

    public ko getTextView() {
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
        ei9 ei9Var = this.L;
        ei9Var.f(i, 24, 24, null);
        bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        lg1 lg1Var = this.J;
        lg1Var.g = 2.0f;
        lg1Var.p = new a09(this, (byte) 1);
        invalidate();
        ei9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new yk6(this, (byte) 23));
            this.W.addListener(new ro4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(i83.h);
            this.W.start();
        }
    }

    public d09(f6c f6cVar, Context context, boolean z) {
        this(cm.M(8.0f), f6cVar, context, z);
    }
}
