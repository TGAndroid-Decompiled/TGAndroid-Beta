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
public abstract class sf1 extends FrameLayout implements evb {
    public final um E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final um J;
    public boolean a;
    public final hvb b;
    public final gta c;
    public final ImageView d;
    public final sj2 e;
    public final vn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public sf1(Context context, hvb hvbVar) {
        super(context);
        this.a = false;
        this.E = new um(300L, this, j63.f);
        this.J = new um(400L, this, j63.h);
        this.b = hvbVar;
        jwb.h(lvb.d6, hvbVar, this);
        gta gtaVar = new gta(getContext());
        this.c = gtaVar;
        gtaVar.setTextSize(16);
        jwb.W(gtaVar, lvb.G6, hvbVar);
        gtaVar.setEllipsizeByGradient(true);
        addView(gtaVar, j0f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        sj2 sj2Var = new sj2(pl.M(7.0f), pl.M(1.35f), lvb.v0(lvb.n6, hvbVar));
        this.e = sj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(sj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        sj2Var.setBounds(0, 0, pl.M(14.0f), pl.M(14.0f));
        addView(imageView, j0f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), false, true, true);
        this.f = vnVar;
        vnVar.setTextColor(lvb.v0(lvb.z6, hvbVar));
        vnVar.b(0.4f, 120L, j63.g);
        vnVar.setTextSize(pl.M(13.0f));
        addView(vnVar, j0f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        wf1.I.setColor(lvb.v0(lvb.Fi, hvbVar));
        wf1.J.setColor(lvb.v0(lvb.V8, hvbVar));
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
                i2 = 2131743242;
            } else if (this.H) {
                i2 = 2131743243;
            } else {
                i2 = 2131743241;
            }
            vnVar.c(ag6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743246;
            } else if (this.H) {
                i = 2131743247;
            } else {
                i = 2131743245;
            }
            vnVar.c(ag6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new rf1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(j63.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = lvb.z6;
        hvb hvbVar = this.b;
        int f3 = mo2.f(this.F, lvb.v0(i3, hvbVar), lvb.v0(lvb.n6, hvbVar));
        this.e.b(f3);
        vnVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.V8));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        gta gtaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(ag6.M0(2131743244, null));
            spannableString.setSpan(new jr4(lvb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            gtaVar.l(spannableStringBuilder, false);
            return;
        }
        gtaVar.l("@" + str, false);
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
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f), wf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(cq1.A(2, pl.M(35.0f), drawableArr[1]), cq1.z(2, pl.M(29.0f), drawableArr[1]), cq1.x(2, pl.M(35.0f), drawableArr[1]), cq1.j(2, pl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = wf1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(pl.M(35.0f), pl.M(29.0f), pl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(cq1.A(2, pl.M(35.0f), drawableArr[0]), cq1.z(2, pl.M(29.0f), drawableArr[0]), cq1.x(2, pl.M(35.0f), drawableArr[0]), cq1.j(2, pl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = lvb.j0.getAlpha();
            lvb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(pl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), lvb.j0);
            lvb.j0.setAlpha(alpha);
        }
        Paint paint2 = wf1.K;
        paint2.setColor(lvb.w0(null, lvb.Li, false));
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
            ofFloat.addUpdateListener(new rf1(this, (byte) 0));
            this.s.addListener(new z7((byte) 12, this, z));
            this.s.setInterpolator(j63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        sj2 sj2Var;
        vn vnVar;
        hvb hvbVar = this.b;
        try {
            wf1.I.setColor(lvb.v0(lvb.Fi, hvbVar));
            wf1.J.setColor(lvb.v0(lvb.V8, hvbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (sj2Var = this.e) != null && (vnVar = this.f) != null) {
                int f = mo2.f(this.F, lvb.v0(lvb.z6, hvbVar), lvb.v0(lvb.n6, hvbVar));
                sj2Var.b(f);
                vnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
