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
public class ct8 extends FrameLayout implements fh6 {
    public ValueAnimator H;
    Path I;
    public final uf1 J;
    public boolean K;
    public final sa9 L;
    public boolean M;
    public boolean N;
    public zz2 O;
    public boolean P;
    public boolean Q;
    public final sn R;
    public final sn S;
    public xj2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final wie c;
    public float d;
    public boolean e;
    public long f;
    public final zs8 h;
    public final at8 n;
    public final at8 r;
    public final int s;
    public boolean w;
    public float x;
    public final bt8 y;

    public ct8(int i, wie wieVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new zs8(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new sn(this);
        this.S = new sn(this);
        this.U = 0.0f;
        this.s = i;
        uf1 uf1Var = new uf1();
        this.J = uf1Var;
        uf1Var.n = 1.2f;
        uf1Var.k = false;
        uf1Var.m = 4.0f;
        LinearLayout j = g59.j(context, 0);
        at8 at8Var = new at8(this, context, (byte) 0);
        this.n = at8Var;
        at8Var.b(0.35f, 350L, h63.h);
        at8Var.setGravity(17);
        at8Var.setTextColor(-1);
        at8Var.setTextSize(nm.M(14.0f));
        at8Var.setTypeface(nm.o());
        ?? imageView = new ImageView(context);
        this.L = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        bt8 bt8Var = new bt8(this, context);
        this.y = bt8Var;
        bt8Var.addView(j, nqh.e(-2, -2, 17));
        int p = ro2.p(-1, 120);
        bt8Var.setBackground(aje.h0(i, i, i, i, 0, p, p));
        j.addView(at8Var, nqh.r(-2, -2, 16));
        j.addView((View) imageView, nqh.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(bt8Var);
        setOutlineProvider(xef.b);
        setClipToOutline(true);
        cxh.b(this, 0.02f, 1.2f);
        if (z) {
            at8 at8Var2 = new at8(this, context, (byte) 1);
            this.r = at8Var2;
            at8Var2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
            at8Var2.setGravity(17);
            cke.U(at8Var2, aje.Bi, wieVar);
            at8Var2.setTextSize(nm.M(14.0f));
            at8Var2.setTypeface(nm.o());
            at8Var2.getDrawable().K = true;
            int M = nm.M(8.0f);
            int p2 = ro2.p(-1, 120);
            at8Var2.setBackground(aje.h0(M, M, M, M, 0, p2, p2));
            addView(at8Var2);
            paint.setColor(aje.u0(aje.xi, wieVar));
            this.b = true;
            this.c = wieVar;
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
        at8 at8Var = this.n;
        if (z && at8Var.c.h()) {
            at8Var.a();
        }
        at8Var.c(str, z, true);
        bt8 bt8Var = this.y;
        bt8Var.setContentDescription(str);
        if (!this.Q) {
            bt8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        at8 at8Var = this.r;
        at8Var.c(charSequence, z2, true);
        at8Var.setContentDescription(charSequence);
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
        this.H.addListener(new gx7(this, (byte) 28));
        this.H.setDuration(250L);
        this.H.setInterpolator(h63.f);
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
        zz2 zz2Var = this.O;
        at8 at8Var = this.r;
        if (zz2Var != null) {
            yz2 yz2Var = zz2Var.a;
            if (yz2Var.g == 0) {
                M = 0;
            } else {
                M = nm.M(11.0f) + yz2Var.r;
            }
            sn snVar = this.R;
            snVar.f(false, ((M * 0.85f) + nm.M(3.0f)) / 2.0f);
            float e = (at8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + nm.M(3.0f);
            sn snVar2 = this.S;
            snVar2.f(false, e);
            at8Var.setTranslationX(-snVar.c);
            this.O.setTranslationX(snVar2.c - snVar.c);
        } else if (at8Var != null) {
            at8Var.setTranslationX(0.0f);
        }
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z2 = y21.a;
        boolean z3 = this.N;
        int i2 = (this.x > 1.0f ? 1 : (this.x == 1.0f ? 0 : -1));
        if ((i2 == 0 && this.K) || (!this.P && z3)) {
            z = false;
        } else {
            z = true;
        }
        wie wieVar = this.c;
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
            pt8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f6 = i3;
            canvas.drawRoundRect(rectF, f6, f6, pt8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(aje.u0(aje.xi, wieVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(255);
            float f7 = i3;
            canvas.drawRoundRect(rectF, f7, f7, paint);
        }
        uf1 uf1Var = this.J;
        if (!z3) {
            uf1Var.f = getMeasuredWidth();
            uf1Var.a(i3, canvas, rectF, null);
        }
        if (z) {
            dj2 e2 = dj2.e();
            if (!z3 && uf1Var.g < f) {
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
                paint.setColor(aje.u0(aje.xi, wieVar));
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
        at8 at8Var = this.r;
        at8Var.setAlpha(f);
        at8Var.setTranslationY((1.0f - this.x) * nm.M(12.0f));
        bt8 bt8Var = this.y;
        bt8Var.setAlpha(1.0f - this.x);
        bt8Var.setTranslationY((-nm.M(12.0f)) * this.x);
        int i2 = 0;
        if (this.x == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        bt8Var.setVisibility(i);
        if (this.x == 0.0f) {
            i2 = 4;
        }
        at8Var.setVisibility(i2);
        invalidate();
    }

    public sa9 getIconView() {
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
        sa9 sa9Var = this.L;
        sa9Var.f(i, 24, 24, null);
        pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
        if (animatedDrawable.e[1] >= 60) {
            z = true;
        } else {
            z = false;
        }
        animatedDrawable.f0 = z;
        uf1 uf1Var = this.J;
        uf1Var.g = 2.0f;
        uf1Var.p = new zs8(this, (byte) 1);
        invalidate();
        sa9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new ja6(this, (byte) 25));
            this.W.addListener(new vl4(this, z, (byte) 23));
            this.W.setDuration(320L);
            this.W.setInterpolator(h63.h);
            this.W.start();
        }
    }

    public ct8(wie wieVar, Context context, boolean z) {
        this(nm.M(8.0f), wieVar, context, z);
    }
}
