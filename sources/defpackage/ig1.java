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
public abstract class ig1 extends FrameLayout implements tie {
    public final sn H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final sn N;
    public boolean a;
    public final wie b;
    public final hua c;
    public final ImageView d;
    public final xj2 e;
    public final vo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public g1d w;
    public boolean x;
    public long y;

    public ig1(Context context, wie wieVar) {
        super(context);
        this.a = false;
        this.H = new sn(300L, this, h63.f);
        this.I = true;
        this.N = new sn(400L, this, h63.h);
        this.b = wieVar;
        cke.h(aje.X5, wieVar, this);
        hua huaVar = new hua(getContext());
        this.c = huaVar;
        huaVar.setTextSize(16);
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setEllipsizeByGradient(true);
        addView(huaVar, nqh.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        xj2 xj2Var = new xj2(nm.M(7.0f), nm.M(1.35f), aje.u0(aje.h6, wieVar));
        this.e = xj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(xj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        xj2Var.setBounds(0, 0, nm.M(14.0f), nm.M(14.0f));
        addView(imageView, nqh.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), false, true, true);
        this.f = voVar;
        voVar.setTextColor(aje.u0(aje.t6, wieVar));
        voVar.b(0.4f, 120L, h63.g);
        voVar.setTextSize(nm.M(13.0f));
        addView(voVar, nqh.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        mg1.L.setColor(aje.u0(aje.xi, wieVar));
        mg1.M.setColor(aje.u0(aje.P8, wieVar));
    }

    public final void a(g1d g1dVar, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = g1dVar;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = g1dVar.active;
        if (j == 0 && g1dVar.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(g1dVar.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        vo voVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743095;
            } else if (this.L) {
                i2 = 2131743096;
            } else {
                i2 = 2131743094;
            }
            voVar.c(ki6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743099;
            } else if (this.L) {
                i = 2131743100;
            } else {
                i = 2131743098;
            }
            voVar.c(ki6.M0(i, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new hg1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(h63.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = aje.t6;
        wie wieVar = this.b;
        int f3 = ro2.f(this.J, aje.u0(i3, wieVar), aje.u0(aje.h6, wieVar));
        this.e.b(f3);
        voVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        hua huaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(ki6.M0(2131743097, null));
            spannableString.setSpan(new at4(aje.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            huaVar.l(spannableStringBuilder, false);
            return;
        }
        huaVar.l("@" + str, false);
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
            canvas.drawCircle(nm.M(35.0f), nm.M(29.0f), nm.M(16.0f), mg1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(mq1.z(2, nm.M(35.0f), drawableArr[1]), mq1.y(2, nm.M(29.0f), drawableArr[1]), mq1.w(2, nm.M(35.0f), drawableArr[1]), mq1.j(2, nm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = mg1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(nm.M(35.0f), nm.M(29.0f), nm.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(mq1.z(2, nm.M(35.0f), drawableArr[0]), mq1.y(2, nm.M(29.0f), drawableArr[0]), mq1.w(2, nm.M(35.0f), drawableArr[0]), mq1.j(2, nm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = aje.h0.getAlpha();
            aje.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(nm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), aje.h0);
            aje.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = mg1.N;
        paint2.setColor(aje.v0(null, aje.Di, false));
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
            ofFloat.addUpdateListener(new hg1(this, (byte) 0));
            this.s.addListener(new y7(this, z, (byte) 11));
            this.s.setInterpolator(h63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        xj2 xj2Var;
        vo voVar;
        wie wieVar = this.b;
        try {
            mg1.L.setColor(aje.u0(aje.xi, wieVar));
            mg1.M.setColor(aje.u0(aje.P8, wieVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (xj2Var = this.e) != null && (voVar = this.f) != null) {
                int f = ro2.f(this.J, aje.u0(aje.t6, wieVar), aje.u0(aje.h6, wieVar));
                xj2Var.b(f);
                voVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
