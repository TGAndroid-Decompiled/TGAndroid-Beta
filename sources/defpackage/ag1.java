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
import org.telegram.tgnet.TLRPC;
public abstract class ag1 extends FrameLayout implements bwb {
    public final fn E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final fn J;
    public boolean a;
    public final ewb b;
    public final kua c;
    public final ImageView d;
    public final bk2 e;
    public final io f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public ag1(Context context, ewb ewbVar) {
        super(context);
        this.a = false;
        this.E = new fn(300L, this, r63.f);
        this.J = new fn(400L, this, r63.h);
        this.b = ewbVar;
        hxb.h(jwb.d6, ewbVar, this);
        kua kuaVar = new kua(getContext());
        this.c = kuaVar;
        kuaVar.setTextSize(16);
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setEllipsizeByGradient(true);
        addView(kuaVar, b1f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        bk2 bk2Var = new bk2(am.M(7.0f), am.M(1.35f), jwb.w0(jwb.n6, ewbVar));
        this.e = bk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(bk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        bk2Var.setBounds(0, 0, am.M(14.0f), am.M(14.0f));
        addView(imageView, b1f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), false, true, true);
        this.f = ioVar;
        ioVar.setTextColor(jwb.w0(jwb.z6, ewbVar));
        ioVar.b(0.4f, 120L, r63.g);
        ioVar.setTextSize(am.M(13.0f));
        addView(ioVar, b1f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232215).mutate(), context.getDrawable(2131232216).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        eg1.I.setColor(jwb.w0(jwb.Di, ewbVar));
        eg1.J.setColor(jwb.w0(jwb.V8, ewbVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        boolean z3;
        int i;
        boolean z4;
        int i2;
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.I = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.I;
        io ioVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743220;
            } else if (this.H) {
                i2 = 2131743221;
            } else {
                i2 = 2131743219;
            }
            ioVar.c(jh6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743224;
            } else if (this.H) {
                i = 2131743225;
            } else {
                i = 2131743223;
            }
            ioVar.c(jh6.M0(i, null), z2, !this.H);
        }
        if (!this.H && !this.I) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.F;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new zf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(r63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = jwb.z6;
        ewb ewbVar = this.b;
        int f3 = vo2.f(this.F, jwb.w0(i3, ewbVar), jwb.w0(jwb.n6, ewbVar));
        this.e.b(f3);
        ioVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        kua kuaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(jh6.M0(2131743222, null));
            spannableString.setSpan(new pr4(jwb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            kuaVar.l(spannableStringBuilder, false);
            return;
        }
        kuaVar.l("@" + str, false);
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
        if (this.H) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.J.e(false, f);
        int i = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(am.M(35.0f), am.M(29.0f), am.M(16.0f), eg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(kq1.A(2, am.M(35.0f), drawableArr[1]), kq1.z(2, am.M(29.0f), drawableArr[1]), kq1.x(2, am.M(35.0f), drawableArr[1]), kq1.k(2, am.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = eg1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(am.M(35.0f), am.M(29.0f), am.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(kq1.A(2, am.M(35.0f), drawableArr[0]), kq1.z(2, am.M(29.0f), drawableArr[0]), kq1.x(2, am.M(35.0f), drawableArr[0]), kq1.k(2, am.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = jwb.j0.getAlpha();
            jwb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(am.M(70.0f), getHeight() - 1, getWidth(), getHeight(), jwb.j0);
            jwb.j0.setAlpha(alpha);
        }
        Paint paint2 = eg1.K;
        paint2.setColor(jwb.x0(null, jwb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = am.P;
        rectF.set(getWidth() - am.M(37.0f), am.M(25.0f), getWidth() - am.M(21.0f), am.M(27.0f));
        canvas.drawRoundRect(rectF, am.M(0.3f), am.M(0.3f), paint2);
        rectF.set(getWidth() - am.M(37.0f), am.M(31.0f), getWidth() - am.M(21.0f), am.M(33.0f));
        canvas.drawRoundRect(rectF, am.M(0.3f), am.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new zf1(this, (byte) 0));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(r63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        bk2 bk2Var;
        io ioVar;
        ewb ewbVar = this.b;
        try {
            eg1.I.setColor(jwb.w0(jwb.Di, ewbVar));
            eg1.J.setColor(jwb.w0(jwb.V8, ewbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (bk2Var = this.e) != null && (ioVar = this.f) != null) {
                int f = vo2.f(this.F, jwb.w0(jwb.z6, ewbVar), jwb.w0(jwb.n6, ewbVar));
                bk2Var.b(f);
                ioVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
