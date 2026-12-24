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
public class q19 extends FrameLayout implements sn6 {
    public ValueAnimator H;
    Path I;
    public final jh1 J;
    public boolean K;
    public final yj9 L;
    public boolean M;
    public boolean N;
    public c33 O;
    public boolean P;
    public boolean Q;
    public final io R;
    public final io S;
    public tm2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final h8c c;
    public float d;
    public boolean e;
    public long f;
    public final n19 h;
    public final o19 n;
    public final o19 r;
    public final int s;
    public boolean w;
    public float x;
    public final p19 y;

    public q19(int i, h8c h8cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new n19(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new io(this);
        this.S = new io(this);
        this.U = 0.0f;
        this.s = i;
        jh1 jh1Var = new jh1();
        this.J = jh1Var;
        jh1Var.n = 1.2f;
        jh1Var.k = false;
        jh1Var.m = 4.0f;
        LinearLayout j = dg9.j(context, 0);
        o19 o19Var = new o19(this, context, (byte) 0);
        this.n = o19Var;
        o19Var.b(0.35f, 350L, m93.h);
        o19Var.setGravity(17);
        o19Var.setTextColor(-1);
        o19Var.setTextSize(cn.M(14.0f));
        o19Var.setTypeface(cn.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        p19 p19Var = new p19(this, context);
        this.y = p19Var;
        p19Var.addView(j, mgf.e(-2, -2, 17));
        int p = or2.p(-1, 120);
        p19Var.setBackground(l8c.h0(i, i, i, i, 0, p, p));
        j.addView(o19Var, mgf.r(-2, -2, 16));
        j.addView((View) imageView, mgf.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(p19Var);
        setOutlineProvider(d5d.b);
        setClipToOutline(true);
        anf.b(this, 0.02f, 1.2f);
        if (z) {
            o19 o19Var2 = new o19(this, context, (byte) 1);
            this.r = o19Var2;
            o19Var2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
            o19Var2.setGravity(17);
            n9c.U(o19Var2, l8c.Bi, h8cVar);
            o19Var2.setTextSize(cn.M(14.0f));
            o19Var2.setTypeface(cn.o());
            o19Var2.getDrawable().K = true;
            int M = cn.M(8.0f);
            int p2 = or2.p(-1, 120);
            o19Var2.setBackground(l8c.h0(M, M, M, M, 0, p2, p2));
            addView(o19Var2);
            paint.setColor(l8c.u0(l8c.xi, h8cVar));
            this.b = true;
            this.c = h8cVar;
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
        o19 o19Var = this.n;
        if (z && o19Var.c.h()) {
            o19Var.a();
        }
        o19Var.c(str, z, true);
        p19 p19Var = this.y;
        p19Var.setContentDescription(str);
        if (!this.Q) {
            p19Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        o19 o19Var = this.r;
        o19Var.c(charSequence, z2, true);
        o19Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new xg0(this, (byte) 9));
        this.H.addListener(new o58(this, (byte) 27));
        this.H.setDuration(250L);
        this.H.setInterpolator(m93.f);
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
        c33 c33Var = this.O;
        o19 o19Var = this.r;
        if (c33Var != null) {
            b33 b33Var = c33Var.a;
            if (b33Var.g == 0) {
                M = 0;
            } else {
                M = cn.M(11.0f) + b33Var.r;
            }
            io ioVar = this.R;
            ioVar.f(false, ((M * 0.85f) + cn.M(3.0f)) / 2.0f);
            float e = (o19Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + cn.M(3.0f);
            io ioVar2 = this.S;
            ioVar2.f(false, e);
            o19Var.setTranslationX(-ioVar.c);
            this.O.setTranslationX(ioVar2.c - ioVar.c);
        } else if (o19Var != null) {
            o19Var.setTranslationX(0.0f);
        }
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = g41.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        h8c h8cVar = this.c;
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
            d29.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, d29.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(l8c.u0(l8c.xi, h8cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        jh1 jh1Var = this.J;
        if (!z3) {
            jh1Var.f = getMeasuredWidth();
            jh1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            zl2 e2 = zl2.e();
            if (!z3 && jh1Var.g < f) {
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
                paint.setColor(l8c.u0(l8c.xi, h8cVar));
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
        o19 o19Var = this.r;
        o19Var.setAlpha(f);
        o19Var.setTranslationY((1.0f - this.x) * cn.M(12.0f));
        p19 p19Var = this.y;
        p19Var.setAlpha(1.0f - this.x);
        p19Var.setTranslationY((-cn.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        p19Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        o19Var.setVisibility(i2);
        invalidate();
    }

    public yj9 getIconView() {
        return this.L;
    }

    public kp getTextView() {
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
        yj9 yj9Var = this.L;
        yj9Var.f(i, 24, 24, null);
        vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        jh1 jh1Var = this.J;
        jh1Var.g = 2.0f;
        jh1Var.p = new n19(this, (byte) 1);
        invalidate();
        yj9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new bm6(this, (byte) 24));
            this.W.addListener(new yp4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(m93.h);
            this.W.start();
        }
    }

    public q19(h8c h8cVar, Context context, boolean z) {
        this(cn.M(8.0f), h8cVar, context, z);
    }
}
