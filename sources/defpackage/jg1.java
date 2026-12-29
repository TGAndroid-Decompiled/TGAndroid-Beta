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
public abstract class jg1 extends FrameLayout implements rle {
    public final sn H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final sn N;
    public boolean a;
    public final ule b;
    public final bwa c;
    public final ImageView d;
    public final yj2 e;
    public final vo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public a4d w;
    public boolean x;
    public long y;

    public jg1(Context context, ule uleVar) {
        super(context);
        this.a = false;
        this.H = new sn(300L, this, i63.f);
        this.I = true;
        this.N = new sn(400L, this, i63.h);
        this.b = uleVar;
        ane.h(yle.X5, uleVar, this);
        bwa bwaVar = new bwa(getContext());
        this.c = bwaVar;
        bwaVar.setTextSize(16);
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setEllipsizeByGradient(true);
        addView(bwaVar, euh.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        yj2 yj2Var = new yj2(nm.M(7.0f), nm.M(1.35f), yle.u0(yle.h6, uleVar));
        this.e = yj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(yj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        yj2Var.setBounds(0, 0, nm.M(14.0f), nm.M(14.0f));
        addView(imageView, euh.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), false, true, true);
        this.f = voVar;
        voVar.setTextColor(yle.u0(yle.t6, uleVar));
        voVar.b(0.4f, 120L, i63.g);
        voVar.setTextSize(nm.M(13.0f));
        addView(voVar, euh.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        ng1.L.setColor(yle.u0(yle.xi, uleVar));
        ng1.M.setColor(yle.u0(yle.P8, uleVar));
    }

    public final void a(a4d a4dVar, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = a4dVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = a4dVar.active;
        if (j == 0 && a4dVar.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(a4dVar.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        vo voVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743061;
            } else if (this.L) {
                i2 = 2131743062;
            } else {
                i2 = 2131743060;
            }
            voVar.c(fj6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743065;
            } else if (this.L) {
                i = 2131743066;
            } else {
                i = 2131743064;
            }
            voVar.c(fj6.M0(i, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new ig1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(i63.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = yle.t6;
        ule uleVar = this.b;
        int f3 = so2.f(this.J, yle.u0(i3, uleVar), yle.u0(yle.h6, uleVar));
        this.e.b(f3);
        voVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        bwa bwaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(fj6.M0(2131743063, null));
            spannableString.setSpan(new bt4(yle.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            bwaVar.l(spannableStringBuilder, false);
            return;
        }
        bwaVar.l("@" + str, false);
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
            canvas.drawCircle(nm.M(35.0f), nm.M(29.0f), nm.M(16.0f), ng1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(oq1.z(2, nm.M(35.0f), drawableArr[1]), oq1.y(2, nm.M(29.0f), drawableArr[1]), oq1.w(2, nm.M(35.0f), drawableArr[1]), oq1.j(2, nm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = ng1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(nm.M(35.0f), nm.M(29.0f), nm.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(oq1.z(2, nm.M(35.0f), drawableArr[0]), oq1.y(2, nm.M(29.0f), drawableArr[0]), oq1.w(2, nm.M(35.0f), drawableArr[0]), oq1.j(2, nm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = yle.h0.getAlpha();
            yle.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(nm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), yle.h0);
            yle.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = ng1.N;
        paint2.setColor(yle.v0(null, yle.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = nm.P;
        rectF.set(getWidth() - nm.M(37.0f), nm.M(25.0f), getWidth() - nm.M(21.0f), nm.M(27.0f));
        canvas.drawRoundRect(rectF, nm.M(0.3f), nm.M(0.3f), paint2);
        rectF.set(getWidth() - nm.M(37.0f), nm.M(31.0f), getWidth() - nm.M(21.0f), nm.M(33.0f));
        canvas.drawRoundRect(rectF, nm.M(0.3f), nm.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new ig1(this, (byte) 0));
            this.s.addListener(new y7(this, z, (byte) 11));
            this.s.setInterpolator(i63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        yj2 yj2Var;
        vo voVar;
        ule uleVar = this.b;
        try {
            ng1.L.setColor(yle.u0(yle.xi, uleVar));
            ng1.M.setColor(yle.u0(yle.P8, uleVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (yj2Var = this.e) != null && (voVar = this.f) != null) {
                int f = so2.f(this.J, yle.u0(yle.t6, uleVar), yle.u0(yle.h6, uleVar));
                yj2Var.b(f);
                voVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
