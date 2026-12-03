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
public abstract class tf1 extends FrameLayout implements ptb {
    public final um E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final um J;
    public boolean a;
    public final stb b;
    public final ura c;
    public final ImageView d;
    public final tj2 e;
    public final vn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public tf1(Context context, stb stbVar) {
        super(context);
        this.a = false;
        this.E = new um(300L, this, k63.f);
        this.J = new um(400L, this, k63.h);
        this.b = stbVar;
        uub.h(wtb.d6, stbVar, this);
        ura uraVar = new ura(getContext());
        this.c = uraVar;
        uraVar.setTextSize(16);
        uub.W(uraVar, wtb.G6, stbVar);
        uraVar.setEllipsizeByGradient(true);
        addView(uraVar, sye.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        tj2 tj2Var = new tj2(pl.M(7.0f), pl.M(1.35f), wtb.v0(wtb.n6, stbVar));
        this.e = tj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(tj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        tj2Var.setBounds(0, 0, pl.M(14.0f), pl.M(14.0f));
        addView(imageView, sye.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), false, true, true);
        this.f = vnVar;
        vnVar.setTextColor(wtb.v0(wtb.z6, stbVar));
        vnVar.b(0.4f, 120L, k63.g);
        vnVar.setTextSize(pl.M(13.0f));
        addView(vnVar, sye.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        xf1.I.setColor(wtb.v0(wtb.Fi, stbVar));
        xf1.J.setColor(wtb.v0(wtb.V8, stbVar));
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
        vn vnVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743285;
            } else if (this.H) {
                i2 = 2131743286;
            } else {
                i2 = 2131743284;
            }
            vnVar.c(qf6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743289;
            } else if (this.H) {
                i = 2131743290;
            } else {
                i = 2131743288;
            }
            vnVar.c(qf6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new sf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(k63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = wtb.z6;
        stb stbVar = this.b;
        int f3 = mo2.f(this.F, wtb.v0(i3, stbVar), wtb.v0(wtb.n6, stbVar));
        this.e.b(f3);
        vnVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ura uraVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(qf6.M0(2131743287, null));
            spannableString.setSpan(new br4(wtb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            uraVar.l(spannableStringBuilder, false);
            return;
        }
        uraVar.l("@" + str, false);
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
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f), xf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(dq1.A(2, pl.M(35.0f), drawableArr[1]), dq1.y(2, pl.M(29.0f), drawableArr[1]), dq1.w(2, pl.M(35.0f), drawableArr[1]), dq1.j(2, pl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = xf1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(dq1.A(2, pl.M(35.0f), drawableArr[0]), dq1.y(2, pl.M(29.0f), drawableArr[0]), dq1.w(2, pl.M(35.0f), drawableArr[0]), dq1.j(2, pl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(pl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), wtb.j0);
            wtb.j0.setAlpha(alpha);
        }
        Paint paint2 = xf1.K;
        paint2.setColor(wtb.w0(null, wtb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = pl.P;
        rectF.set(getWidth() - pl.M(37.0f), pl.M(25.0f), getWidth() - pl.M(21.0f), pl.M(27.0f));
        canvas.drawRoundRect(rectF, pl.M(0.3f), pl.M(0.3f), paint2);
        rectF.set(getWidth() - pl.M(37.0f), pl.M(31.0f), getWidth() - pl.M(21.0f), pl.M(33.0f));
        canvas.drawRoundRect(rectF, pl.M(0.3f), pl.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new sf1(this, (byte) 0));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(k63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        tj2 tj2Var;
        vn vnVar;
        stb stbVar = this.b;
        try {
            xf1.I.setColor(wtb.v0(wtb.Fi, stbVar));
            xf1.J.setColor(wtb.v0(wtb.V8, stbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (tj2Var = this.e) != null && (vnVar = this.f) != null) {
                int f = mo2.f(this.F, wtb.v0(wtb.z6, stbVar), wtb.v0(wtb.n6, stbVar));
                tj2Var.b(f);
                vnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
