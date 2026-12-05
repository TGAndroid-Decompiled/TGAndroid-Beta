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
public class dr8 extends FrameLayout implements ve6 {
    public final gf1 E;
    public boolean F;
    public final x89 G;
    public boolean H;
    public boolean I;
    public b03 J;
    public boolean K;
    public boolean L;
    public final um M;
    public final um N;
    public sj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final hvb c;
    public float d;
    public boolean e;
    public final br8 f;
    public final br8 h;
    public final int n;
    public boolean r;
    public float s;
    public final cr8 w;
    public ValueAnimator x;
    Path y;

    public dr8(int i, hvb hvbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new um(this);
        this.N = new um(this);
        this.P = 0.0f;
        this.n = i;
        gf1 gf1Var = new gf1();
        this.E = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
        LinearLayout i2 = io9.i(context, 0);
        br8 br8Var = new br8(this, context, (byte) 0);
        this.f = br8Var;
        br8Var.b(0.35f, 350L, j63.h);
        br8Var.setGravity(17);
        br8Var.setTextColor(-1);
        br8Var.setTextSize(pl.M(14.0f));
        br8Var.setTypeface(pl.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        cr8 cr8Var = new cr8(this, context);
        this.w = cr8Var;
        cr8Var.addView(i2, j0f.e(-2, -2, 17));
        int o = mo2.o(-1, 120);
        cr8Var.setBackground(lvb.i0(i, i, i, i, 0, o, o));
        i2.addView(br8Var, j0f.r(-2, -2, 16));
        i2.addView((View) imageView, j0f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(cr8Var);
        setOutlineProvider(ppc.b);
        setClipToOutline(true);
        x6f.b(this, 0.02f, 1.2f);
        if (z) {
            br8 br8Var2 = new br8(this, context, (byte) 1);
            this.h = br8Var2;
            br8Var2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
            br8Var2.setGravity(17);
            jwb.U(br8Var2, lvb.Ji, hvbVar);
            br8Var2.setTextSize(pl.M(14.0f));
            br8Var2.setTypeface(pl.o());
            br8Var2.getDrawable().K = true;
            int M = pl.M(8.0f);
            int o2 = mo2.o(-1, 120);
            br8Var2.setBackground(lvb.i0(M, M, M, M, 0, o2, o2));
            addView(br8Var2);
            paint.setColor(lvb.v0(lvb.Fi, hvbVar));
            this.b = true;
            this.c = hvbVar;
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
        br8 br8Var = this.f;
        if (z && br8Var.c.h()) {
            br8Var.a();
        }
        br8Var.c(str, z, true);
        cr8 cr8Var = this.w;
        cr8Var.setContentDescription(str);
        if (!this.L) {
            cr8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        br8 br8Var = this.h;
        br8Var.c(charSequence, z2, true);
        br8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new af0(this, (byte) 10));
        this.x.addListener(new e58(this, (byte) 22));
        this.x.setDuration(250L);
        this.x.setInterpolator(j63.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        b03 b03Var = this.J;
        br8 br8Var = this.h;
        if (b03Var != null) {
            a03 a03Var = b03Var.a;
            if (a03Var.h == 0) {
                M = 0;
            } else {
                M = pl.M(11.0f) + a03Var.s;
            }
            um umVar = this.M;
            umVar.e(false, ((M * 0.85f) + pl.M(3.0f)) / 2.0f);
            float e = (br8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + pl.M(3.0f);
            um umVar2 = this.N;
            umVar2.e(false, e);
            br8Var.setTranslationX(-umVar.c);
            this.J.setTranslationX(umVar2.c - umVar.c);
        } else if (br8Var != null) {
            br8Var.setTranslationX(0.0f);
        }
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        hvb hvbVar = this.c;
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
                qr8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, qr8.d().e());
            } else {
                if (z) {
                    paint.setColor(lvb.v0(lvb.Fi, hvbVar));
                }
                paint.setAlpha(255);
                float f5 = i2;
                canvas.drawRoundRect(rectF, f5, f5, paint);
            }
            invalidate();
        }
        boolean z3 = e21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            gf1 gf1Var = this.E;
            gf1Var.f = measuredWidth;
            gf1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(lvb.v0(lvb.Fi, hvbVar));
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
        br8 br8Var = this.h;
        br8Var.setAlpha(f);
        br8Var.setTranslationY((1.0f - this.s) * pl.M(12.0f));
        cr8 cr8Var = this.w;
        cr8Var.setAlpha(1.0f - this.s);
        cr8Var.setTranslationY((-pl.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        cr8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        br8Var.setVisibility(i2);
        invalidate();
    }

    public x89 getIconView() {
        return this.G;
    }

    public vn getTextView() {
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
        x89 x89Var = this.G;
        x89Var.f(i, 24, 24, null);
        gf1 gf1Var = this.E;
        gf1Var.g = 2.0f;
        gf1Var.p = new vj8(this, (byte) 8);
        invalidate();
        x89Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new pd6(this, (byte) 19));
            this.R.addListener(new ki4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(j63.h);
            this.R.start();
        }
    }

    public dr8(hvb hvbVar, Context context, boolean z) {
        this(pl.M(8.0f), hvbVar, context, z);
    }
}
