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
public class up8 extends FrameLayout implements le6 {
    public final hf1 E;
    public boolean F;
    public final o79 G;
    public boolean H;
    public boolean I;
    public c03 J;
    public boolean K;
    public boolean L;
    public final um M;
    public final um N;
    public tj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final stb c;
    public float d;
    public boolean e;
    public final sp8 f;
    public final sp8 h;
    public final int n;
    public boolean r;
    public float s;
    public final tp8 w;
    public ValueAnimator x;
    Path y;

    public up8(int i, stb stbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new um(this);
        this.N = new um(this);
        this.P = 0.0f;
        this.n = i;
        hf1 hf1Var = new hf1();
        this.E = hf1Var;
        hf1Var.n = 1.2f;
        hf1Var.k = false;
        hf1Var.m = 4.0f;
        LinearLayout i2 = ep9.i(context, 0);
        sp8 sp8Var = new sp8(this, context, (byte) 0);
        this.f = sp8Var;
        sp8Var.b(0.35f, 350L, k63.h);
        sp8Var.setGravity(17);
        sp8Var.setTextColor(-1);
        sp8Var.setTextSize(pl.M(14.0f));
        sp8Var.setTypeface(pl.o());
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setColorFilter(-1);
        imageView.setVisibility(8);
        tp8 tp8Var = new tp8(this, context);
        this.w = tp8Var;
        tp8Var.addView(i2, sye.e(-2, -2, 17));
        int o = mo2.o(-1, 120);
        tp8Var.setBackground(wtb.i0(i, i, i, i, 0, o, o));
        i2.addView(sp8Var, sye.r(-2, -2, 16));
        i2.addView((View) imageView, sye.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(tp8Var);
        setOutlineProvider(aoc.b);
        setClipToOutline(true);
        d5f.b(this, 0.02f, 1.2f);
        if (z) {
            sp8 sp8Var2 = new sp8(this, context, (byte) 1);
            this.h = sp8Var2;
            sp8Var2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
            sp8Var2.setGravity(17);
            uub.U(sp8Var2, wtb.Ji, stbVar);
            sp8Var2.setTextSize(pl.M(14.0f));
            sp8Var2.setTypeface(pl.o());
            sp8Var2.getDrawable().K = true;
            int M = pl.M(8.0f);
            int o2 = mo2.o(-1, 120);
            sp8Var2.setBackground(wtb.i0(M, M, M, M, 0, o2, o2));
            addView(sp8Var2);
            paint.setColor(wtb.v0(wtb.Fi, stbVar));
            this.b = true;
            this.c = stbVar;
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
        sp8 sp8Var = this.f;
        if (z && sp8Var.c.h()) {
            sp8Var.a();
        }
        sp8Var.c(str, z, true);
        tp8 tp8Var = this.w;
        tp8Var.setContentDescription(str);
        if (!this.L) {
            tp8Var.setOnClickListener(onClickListener);
        }
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        sp8 sp8Var = this.h;
        sp8Var.c(charSequence, z2, true);
        sp8Var.setContentDescription(charSequence);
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
        this.x.addListener(new kb8(this, (byte) 18));
        this.x.setDuration(250L);
        this.x.setInterpolator(k63.f);
        this.x.start();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M;
        c03 c03Var = this.J;
        sp8 sp8Var = this.h;
        if (c03Var != null) {
            b03 b03Var = c03Var.a;
            if (b03Var.h == 0) {
                M = 0;
            } else {
                M = pl.M(11.0f) + b03Var.s;
            }
            um umVar = this.M;
            umVar.e(false, ((M * 0.85f) + pl.M(3.0f)) / 2.0f);
            float e = (sp8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + pl.M(3.0f);
            um umVar2 = this.N;
            umVar2.e(false, e);
            sp8Var.setTranslationX(-umVar.c);
            this.J.setTranslationX(umVar2.c - umVar.c);
        } else if (sp8Var != null) {
            sp8Var.setTranslationX(0.0f);
        }
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        int i = (this.s > 1.0f ? 1 : (this.s == 1.0f ? 0 : -1));
        stb stbVar = this.c;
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
                hq8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f4 = i2;
                canvas.drawRoundRect(rectF, f4, f4, hq8.d().e());
            } else {
                if (z) {
                    paint.setColor(wtb.v0(wtb.Fi, stbVar));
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
            hf1 hf1Var = this.E;
            hf1Var.f = measuredWidth;
            hf1Var.a(i2, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(wtb.v0(wtb.Fi, stbVar));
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
        sp8 sp8Var = this.h;
        sp8Var.setAlpha(f);
        sp8Var.setTranslationY((1.0f - this.s) * pl.M(12.0f));
        tp8 tp8Var = this.w;
        tp8Var.setAlpha(1.0f - this.s);
        tp8Var.setTranslationY((-pl.M(12.0f)) * this.s);
        int i2 = 0;
        if (this.s == 1.0f) {
            i = 4;
        } else {
            i = 0;
        }
        tp8Var.setVisibility(i);
        if (this.s == 0.0f) {
            i2 = 4;
        }
        sp8Var.setVisibility(i2);
        invalidate();
    }

    public o79 getIconView() {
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
        o79 o79Var = this.G;
        o79Var.f(i, 24, 24, null);
        hf1 hf1Var = this.E;
        hf1Var.g = 2.0f;
        hf1Var.p = new rj8(this, (byte) 4);
        invalidate();
        o79Var.setVisibility(0);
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
            ofFloat.addUpdateListener(new mt7(this, (byte) 15));
            this.R.addListener(new ai4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(k63.h);
            this.R.start();
        }
    }

    public up8(stb stbVar, Context context, boolean z) {
        this(pl.M(8.0f), stbVar, context, z);
    }
}
