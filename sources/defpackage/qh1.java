package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public abstract class qh1 extends FrameLayout implements hrd {
    public final go H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final go N;
    public boolean a;
    public final krd b;
    public final i5b c;
    public final ImageView d;
    public final lm2 e;
    public final ip f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public cgc w;
    public boolean x;
    public long y;

    public qh1(Context context, krd krdVar) {
        super(context);
        this.a = false;
        this.H = new go(300L, this, d93.f);
        this.I = true;
        this.N = new go(400L, this, d93.h);
        this.b = krdVar;
        qsd.h(ord.X5, krdVar, this);
        i5b i5bVar = new i5b(getContext());
        this.c = i5bVar;
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setEllipsizeByGradient(true);
        addView(i5bVar, tzg.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        lm2 lm2Var = new lm2(an.M(7.0f), an.M(1.35f), ord.u0(ord.h6, krdVar));
        this.e = lm2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(lm2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        lm2Var.setBounds(0, 0, an.M(14.0f), an.M(14.0f));
        addView(imageView, tzg.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ip ipVar = new ip(getContext(), false, true, true);
        this.f = ipVar;
        ipVar.setTextColor(ord.u0(ord.t6, krdVar));
        ipVar.b(0.4f, 120L, d93.g);
        ipVar.setTextSize(an.M(13.0f));
        addView(ipVar, tzg.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        uh1.L.setColor(ord.u0(ord.xi, krdVar));
        uh1.M.setColor(ord.u0(ord.P8, krdVar));
    }

    public final void a(cgc cgcVar, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = cgcVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = cgcVar.active;
        if (j == 0 && cgcVar.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(cgcVar.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        ip ipVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743095;
            } else if (this.L) {
                i2 = 2131743096;
            } else {
                i2 = 2131743094;
            }
            ipVar.c(qo6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743099;
            } else if (this.L) {
                i = 2131743100;
            } else {
                i = 2131743098;
            }
            ipVar.c(qo6.M0(i, null), z2, !this.L);
        }
        if (!this.L && !this.M) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.J;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new ph1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(d93.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = ord.t6;
        krd krdVar = this.b;
        int f3 = gr2.f(this.J, ord.u0(i3, krdVar), ord.u0(ord.h6, krdVar));
        this.e.b(f3);
        ipVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        i5b i5bVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(qo6.M0(2131743097, null));
            spannableString.setSpan(new zw4(ord.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            i5bVar.l(spannableStringBuilder, false);
            return;
        }
        i5bVar.l("@" + str, false);
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        super.onDraw(canvas);
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.N.f(false, f);
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f), uh1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(xr1.z(2, an.M(35.0f), drawableArr[1]), xr1.y(2, an.M(29.0f), drawableArr[1]), xr1.w(2, an.M(35.0f), drawableArr[1]), xr1.j(2, an.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = uh1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(an.M(35.0f), an.M(29.0f), an.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(xr1.z(2, an.M(35.0f), drawableArr[0]), xr1.y(2, an.M(29.0f), drawableArr[0]), xr1.w(2, an.M(35.0f), drawableArr[0]), xr1.j(2, an.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = ord.h0.getAlpha();
            ord.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(an.M(70.0f), getHeight() - 1, getWidth(), getHeight(), ord.h0);
            ord.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = uh1.N;
        paint2.setColor(ord.v0(null, ord.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = an.P;
        rectF.set(getWidth() - an.M(37.0f), an.M(25.0f), getWidth() - an.M(21.0f), an.M(27.0f));
        canvas.drawRoundRect(rectF, an.M(0.3f), an.M(0.3f), paint2);
        rectF.set(getWidth() - an.M(37.0f), an.M(31.0f), getWidth() - an.M(21.0f), an.M(33.0f));
        canvas.drawRoundRect(rectF, an.M(0.3f), an.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), 1073741824));
    }

    public void setLoading(boolean z) {
        float f;
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d.setVisibility(0);
            float f2 = this.n;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new ph1(this, (byte) 0));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(d93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        lm2 lm2Var;
        ip ipVar;
        krd krdVar = this.b;
        try {
            uh1.L.setColor(ord.u0(ord.xi, krdVar));
            uh1.M.setColor(ord.u0(ord.P8, krdVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (lm2Var = this.e) != null && (ipVar = this.f) != null) {
                int f = gr2.f(this.J, ord.u0(ord.t6, krdVar), ord.u0(ord.h6, krdVar));
                lm2Var.b(f);
                ipVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
