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
public abstract class rf1 extends FrameLayout implements tqb {
    public final mn E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final mn J;
    public boolean a;
    public final wqb b;
    public final yoa c;
    public final ImageView d;
    public final kj2 e;
    public final jo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public rf1(Context context, wqb wqbVar) {
        super(context);
        this.a = false;
        this.E = new mn(300L, this, r53.f);
        this.J = new mn(400L, this, r53.h);
        this.b = wqbVar;
        asb.h(brb.d6, wqbVar, this);
        yoa yoaVar = new yoa(getContext());
        this.c = yoaVar;
        yoaVar.setTextSize(16);
        asb.W(yoaVar, brb.G6, wqbVar);
        yoaVar.setEllipsizeByGradient(true);
        addView(yoaVar, dve.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        kj2 kj2Var = new kj2(hm.L(7.0f), hm.L(1.35f), brb.v0(brb.n6, wqbVar));
        this.e = kj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(kj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        kj2Var.setBounds(0, 0, hm.L(14.0f), hm.L(14.0f));
        addView(imageView, dve.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), false, true, true);
        this.f = joVar;
        joVar.setTextColor(brb.v0(brb.z6, wqbVar));
        joVar.b(0.4f, 120L, r53.g);
        joVar.setTextSize(hm.L(13.0f));
        addView(joVar, dve.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232211).mutate(), context.getDrawable(2131232212).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        vf1.I.setColor(brb.v0(brb.Fi, wqbVar));
        vf1.J.setColor(brb.v0(brb.V8, wqbVar));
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
        jo joVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743269;
            } else if (this.H) {
                i2 = 2131743270;
            } else {
                i2 = 2131743268;
            }
            joVar.c(nd6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743273;
            } else if (this.H) {
                i = 2131743274;
            } else {
                i = 2131743272;
            }
            joVar.c(nd6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new qf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(r53.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = brb.z6;
        wqb wqbVar = this.b;
        int f3 = co2.f(this.F, brb.v0(i3, wqbVar), brb.v0(brb.n6, wqbVar));
        this.e.b(f3);
        joVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        yoa yoaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(nd6.M0(2131743271, null));
            spannableString.setSpan(new kp4(brb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            yoaVar.l(spannableStringBuilder, false);
            return;
        }
        yoaVar.l("@" + str, false);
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
            canvas.drawCircle(hm.L(35.0f), hm.L(29.0f), hm.L(16.0f), vf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(bq1.A(2, hm.L(35.0f), drawableArr[1]), bq1.y(2, hm.L(29.0f), drawableArr[1]), bq1.w(2, hm.L(35.0f), drawableArr[1]), bq1.i(2, hm.L(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = vf1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(hm.L(35.0f), hm.L(29.0f), hm.L(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(bq1.A(2, hm.L(35.0f), drawableArr[0]), bq1.y(2, hm.L(29.0f), drawableArr[0]), bq1.w(2, hm.L(35.0f), drawableArr[0]), bq1.i(2, hm.L(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = brb.j0.getAlpha();
            brb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(hm.L(70.0f), getHeight() - 1, getWidth(), getHeight(), brb.j0);
            brb.j0.setAlpha(alpha);
        }
        Paint paint2 = vf1.K;
        paint2.setColor(brb.w0(null, brb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = hm.P;
        rectF.set(getWidth() - hm.L(37.0f), hm.L(25.0f), getWidth() - hm.L(21.0f), hm.L(27.0f));
        canvas.drawRoundRect(rectF, hm.L(0.3f), hm.L(0.3f), paint2);
        rectF.set(getWidth() - hm.L(37.0f), hm.L(31.0f), getWidth() - hm.L(21.0f), hm.L(33.0f));
        canvas.drawRoundRect(rectF, hm.L(0.3f), hm.L(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new qf1(this, (byte) 0));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(r53.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        kj2 kj2Var;
        jo joVar;
        wqb wqbVar = this.b;
        try {
            vf1.I.setColor(brb.v0(brb.Fi, wqbVar));
            vf1.J.setColor(brb.v0(brb.V8, wqbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (kj2Var = this.e) != null && (joVar = this.f) != null) {
                int f = co2.f(this.F, brb.v0(brb.z6, wqbVar), brb.v0(brb.n6, wqbVar));
                kj2Var.b(f);
                joVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
