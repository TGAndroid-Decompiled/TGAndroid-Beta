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
public abstract class bg1 extends FrameLayout implements h0c {
    public final gn E;
    public boolean F;
    public float G;
    public ValueAnimator H;
    public boolean I;
    public boolean J;
    public final gn K;
    public boolean a;
    public final k0c b;
    public final xxa c;
    public final ImageView d;
    public final nk2 e;
    public final jo f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public bg1(Context context, k0c k0cVar) {
        super(context);
        this.a = false;
        this.E = new gn(300L, this, a73.f);
        this.F = true;
        this.K = new gn(400L, this, a73.h);
        this.b = k0cVar;
        r1c.h(p0c.X5, k0cVar, this);
        xxa xxaVar = new xxa(getContext());
        this.c = xxaVar;
        xxaVar.setTextSize(16);
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setEllipsizeByGradient(true);
        addView(xxaVar, n6f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        nk2 nk2Var = new nk2(bm.M(7.0f), bm.M(1.35f), p0c.u0(p0c.h6, k0cVar));
        this.e = nk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(nk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        nk2Var.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
        addView(imageView, n6f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), false, true, true);
        this.f = joVar;
        joVar.setTextColor(p0c.u0(p0c.t6, k0cVar));
        joVar.b(0.4f, 120L, a73.g);
        joVar.setTextSize(bm.M(13.0f));
        addView(joVar, n6f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232219).mutate(), context.getDrawable(2131232220).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        fg1.I.setColor(p0c.u0(p0c.xi, k0cVar));
        fg1.J.setColor(p0c.u0(p0c.P8, k0cVar));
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
            this.I = false;
            this.J = false;
            return;
        }
        this.I = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.J = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.J;
        jo joVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743123;
            } else if (this.I) {
                i2 = 2131743124;
            } else {
                i2 = 2131743122;
            }
            joVar.c(wi6.M0(i2, null), z2, !this.I);
        } else {
            if (z6) {
                i = 2131743127;
            } else if (this.I) {
                i = 2131743128;
            } else {
                i = 2131743126;
            }
            joVar.c(wi6.M0(i, null), z2, !this.I);
        }
        if (!this.I && !this.J) {
            z4 = false;
        } else {
            z4 = true;
        }
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.G;
            if (z4) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new ag1(this, (byte) 1));
            this.H.setDuration(120L);
            this.H.setInterpolator(a73.g);
            this.H.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.G = f;
        int i3 = p0c.t6;
        k0c k0cVar = this.b;
        int f3 = fp2.f(this.G, p0c.u0(i3, k0cVar), p0c.u0(p0c.h6, k0cVar));
        this.e.b(f3);
        joVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.P8));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.h6));
    }

    public final void b(String str) {
        if (this.J) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        xxa xxaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(wi6.M0(2131743125, null));
            spannableString.setSpan(new fs4(p0c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            xxaVar.l(spannableStringBuilder, false);
            return;
        }
        xxaVar.l("@" + str, false);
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
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.K.f(false, f);
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        Drawable[] drawableArr = this.h;
        if (i < 0) {
            f3 = 0.0f;
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f), fg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(xr1.A(2, bm.M(35.0f), drawableArr[1]), xr1.z(2, bm.M(29.0f), drawableArr[1]), xr1.x(2, bm.M(35.0f), drawableArr[1]), xr1.m(2, bm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = fg1.I;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(xr1.A(2, bm.M(35.0f), drawableArr[0]), xr1.z(2, bm.M(29.0f), drawableArr[0]), xr1.x(2, bm.M(35.0f), drawableArr[0]), xr1.m(2, bm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.E.f(false, f4);
        if (f6 > f3) {
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(bm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), p0c.h0);
            p0c.h0.setAlpha(alpha);
        }
        if (!this.F) {
            return;
        }
        Paint paint2 = fg1.K;
        paint2.setColor(p0c.v0(null, p0c.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = bm.P;
        rectF.set(getWidth() - bm.M(37.0f), bm.M(25.0f), getWidth() - bm.M(21.0f), bm.M(27.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
        rectF.set(getWidth() - bm.M(37.0f), bm.M(31.0f), getWidth() - bm.M(21.0f), bm.M(33.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new ag1(this, (byte) 0));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(a73.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        nk2 nk2Var;
        jo joVar;
        k0c k0cVar = this.b;
        try {
            fg1.I.setColor(p0c.u0(p0c.xi, k0cVar));
            fg1.J.setColor(p0c.u0(p0c.P8, k0cVar));
            ValueAnimator valueAnimator = this.H;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (nk2Var = this.e) != null && (joVar = this.f) != null) {
                int f = fp2.f(this.G, p0c.u0(p0c.t6, k0cVar), p0c.u0(p0c.h6, k0cVar));
                nk2Var.b(f);
                joVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
