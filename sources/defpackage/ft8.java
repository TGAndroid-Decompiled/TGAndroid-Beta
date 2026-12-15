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
public class ft8 extends FrameLayout implements ah6 {
    public final tf1 E;
    public boolean F;
    public final db9 G;
    public boolean H;
    public boolean I;
    public v03 J;
    public boolean K;
    public boolean L;
    public final gn M;
    public final gn N;
    public nk2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final rxb c;
    public float d;
    public boolean e;
    public final dt8 f;
    public final dt8 h;
    public final int n;
    public boolean r;
    public float s;
    public final et8 w;
    public ValueAnimator x;
    Path y;

    public ft8(int i, rxb rxbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new gn(this);
        this.N = new gn(this);
        this.P = 0.0f;
        this.n = i;
        tf1 tf1Var = new tf1();
        this.E = tf1Var;
        tf1Var.n = 1.2f;
        tf1Var.k = false;
        tf1Var.m = 4.0f;
        LinearLayout i2 = ms9.i(context, 0);
        dt8 dt8Var = new dt8(this, context, (byte) 0);
        this.f = dt8Var;
        dt8Var.b(0.35f, 350L, f73.h);
        dt8Var.setGravity(17);
        dt8Var.setTextColor(-1);
        dt8Var.setTextSize(bm.M(14.0f));
        dt8Var.setTypeface(bm.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        et8 et8Var = new et8(this, context);
        this.w = et8Var;
        et8Var.addView(i2, x2f.e(-2, -2, 17));
        int o = hp2.o(-1, 120);
        et8Var.setBackground(vxb.g0(i, i, i, i, 0, o, o));
        i2.addView(dt8Var, x2f.r(-2, -2, 16));
        i2.addView((View) imageView, x2f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(et8Var);
        setOutlineProvider(zrc.b);
        setClipToOutline(true);
        h9f.b(this, 0.02f, 1.2f);
        if (z) {
            dt8 dt8Var2 = new dt8(this, context, (byte) 1);
            this.h = dt8Var2;
            dt8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            dt8Var2.setGravity(17);
            xyb.U(dt8Var2, vxb.Bi, rxbVar);
            dt8Var2.setTextSize(bm.M(14.0f));
            dt8Var2.setTypeface(bm.o());
            dt8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int o2 = hp2.o(-1, 120);
            dt8Var2.setBackground(vxb.g0(M, M, M, M, 0, o2, o2));
            addView(dt8Var2);
            paint.setColor(vxb.u0(vxb.xi, rxbVar));
            this.b = true;
            this.c = rxbVar;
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
        dt8 dt8Var = this.f;
        if (z && dt8Var.c.h()) {
            dt8Var.a();
        }
        dt8Var.c(str, z, true);
        et8 et8Var = this.w;
        et8Var.setContentDescription(str);
        if (!this.L) {
            et8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        dt8 dt8Var = this.h;
        dt8Var.c(charSequence, z2, true);
        dt8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new lf0(this, (byte) 10));
        this.x.addListener(new x38(this, (byte) 25));
        this.x.setDuration(250L);
        this.x.setInterpolator(f73.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        v03 v03Var = this.J;
        dt8 dt8Var = this.h;
        if (v03Var != null) {
            u03 u03Var = v03Var.a;
            if (u03Var.g == 0) {
                M = 0;
            } else {
                M = bm.M(11.0f) + u03Var.r;
            }
            gn gnVar = this.M;
            gnVar.e(false, ((M * 0.85f) + bm.M(3.0f)) / 2.0f);
            float e = (dt8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.N;
            gnVar2.e(false, e);
            dt8Var.setTranslationX(-gnVar.c);
            this.J.setTranslationX(gnVar2.c - gnVar.c);
        } else if (dt8Var != null) {
            dt8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        rxb rxbVar = this.c;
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
                st8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, st8.d().e());
            } else {
                if (z) {
                    paint.setColor(vxb.u0(vxb.xi, rxbVar));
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
            tf1 tf1Var = this.E;
            tf1Var.f = measuredWidth;
            tf1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(vxb.u0(vxb.xi, rxbVar));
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
        dt8 dt8Var = this.h;
        dt8Var.setAlpha(f);
        dt8Var.setTranslationY((1.0f - this.s) * bm.M(12.0f));
        et8 et8Var = this.w;
        et8Var.setAlpha(1.0f - this.s);
        et8Var.setTranslationY((-bm.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        et8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        dt8Var.setVisibility(i2);
        invalidate();
    }

    public db9 getIconView() {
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
        db9 db9Var = this.G;
        db9Var.f(i, 24, 24, null);
        tf1 tf1Var = this.E;
        tf1Var.g = 2.0f;
        tf1Var.p = new dl8(this, (byte) 13);
        invalidate();
        db9Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new qf6(this, (byte) 22));
            this.R.addListener(new dj4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(f73.h);
            this.R.start();
        }
    }

    public ft8(rxb rxbVar, Context context, boolean z) {
        this(bm.M(8.0f), rxbVar, context, z);
    }
}
