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
public abstract class uf1 extends FrameLayout implements tue {
    public final un H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final un N;
    public boolean a;
    public final wue b;
    public final kpa c;
    public final ImageView d;
    public final mi2 e;
    public final xo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public sad w;
    public boolean x;
    public long y;

    public uf1(Context context, wue wueVar) {
        super(context);
        this.a = false;
        this.H = new un(300L, this, t43.f);
        this.I = true;
        this.N = new un(400L, this, t43.h);
        this.b = wueVar;
        bwe.h(ave.X5, wueVar, this);
        kpa kpaVar = new kpa(getContext());
        this.c = kpaVar;
        kpaVar.setTextSize(16);
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setEllipsizeByGradient(true);
        addView(kpaVar, g2i.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        mi2 mi2Var = new mi2(pm.M(7.0f), pm.M(1.35f), ave.u0(ave.h6, wueVar));
        this.e = mi2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(mi2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        mi2Var.setBounds(0, 0, pm.M(14.0f), pm.M(14.0f));
        addView(imageView, g2i.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        xo xoVar = new xo(getContext(), false, true, true);
        this.f = xoVar;
        xoVar.setTextColor(ave.u0(ave.t6, wueVar));
        xoVar.b(0.4f, 120L, t43.g);
        xoVar.setTextSize(pm.M(13.0f));
        addView(xoVar, g2i.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        yf1.L.setColor(ave.u0(ave.xi, wueVar));
        yf1.M.setColor(ave.u0(ave.P8, wueVar));
    }

    public final void a(sad sadVar, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = sadVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = sadVar.active;
        if (j == 0 && sadVar.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(sadVar.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        xo xoVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743059;
            } else if (this.L) {
                i2 = 2131743060;
            } else {
                i2 = 2131743058;
            }
            xoVar.c(rf6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743063;
            } else if (this.L) {
                i = 2131743064;
            } else {
                i = 2131743062;
            }
            xoVar.c(rf6.M0(i, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new tf1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(t43.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = ave.t6;
        wue wueVar = this.b;
        int f3 = en2.f(this.J, ave.u0(i3, wueVar), ave.u0(ave.h6, wueVar));
        this.e.b(f3);
        xoVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.P8));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        kpa kpaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(rf6.M0(2131743061, null));
            spannableString.setSpan(new nq4(ave.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            kpaVar.l(spannableStringBuilder, false);
            return;
        }
        kpaVar.l("@" + str, false);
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
            canvas.drawCircle(pm.M(35.0f), pm.M(29.0f), pm.M(16.0f), yf1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(vp1.z(2, pm.M(35.0f), drawableArr[1]), vp1.y(2, pm.M(29.0f), drawableArr[1]), vp1.w(2, pm.M(35.0f), drawableArr[1]), vp1.j(2, pm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = yf1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(pm.M(35.0f), pm.M(29.0f), pm.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(vp1.z(2, pm.M(35.0f), drawableArr[0]), vp1.y(2, pm.M(29.0f), drawableArr[0]), vp1.w(2, pm.M(35.0f), drawableArr[0]), vp1.j(2, pm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = ave.h0.getAlpha();
            ave.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(pm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), ave.h0);
            ave.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = yf1.N;
        paint2.setColor(ave.v0(null, ave.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = pm.P;
        rectF.set(getWidth() - pm.M(37.0f), pm.M(25.0f), getWidth() - pm.M(21.0f), pm.M(27.0f));
        canvas.drawRoundRect(rectF, pm.M(0.3f), pm.M(0.3f), paint2);
        rectF.set(getWidth() - pm.M(37.0f), pm.M(31.0f), getWidth() - pm.M(21.0f), pm.M(33.0f));
        canvas.drawRoundRect(rectF, pm.M(0.3f), pm.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new tf1(this, (byte) 0));
            this.s.addListener(new a8(this, z, (byte) 11));
            this.s.setInterpolator(t43.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        mi2 mi2Var;
        xo xoVar;
        wue wueVar = this.b;
        try {
            yf1.L.setColor(ave.u0(ave.xi, wueVar));
            yf1.M.setColor(ave.u0(ave.P8, wueVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (mi2Var = this.e) != null && (xoVar = this.f) != null) {
                int f = en2.f(this.J, ave.u0(ave.t6, wueVar), ave.u0(ave.h6, wueVar));
                mi2Var.b(f);
                xoVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
