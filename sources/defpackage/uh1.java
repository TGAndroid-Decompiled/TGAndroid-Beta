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
public abstract class uh1 extends FrameLayout implements w6c {
    public final io H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final io N;
    public boolean a;
    public final z6c b;
    public final q4b c;
    public final ImageView d;
    public final rm2 e;
    public final kp f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public uh1(Context context, z6c z6cVar) {
        super(context);
        this.a = false;
        this.H = new io(300L, this, k93.f);
        this.I = true;
        this.N = new io(400L, this, k93.h);
        this.b = z6cVar;
        f8c.h(d7c.X5, z6cVar, this);
        q4b q4bVar = new q4b(getContext());
        this.c = q4bVar;
        q4bVar.setTextSize(16);
        f8c.W(q4bVar, d7c.A6, z6cVar);
        q4bVar.setEllipsizeByGradient(true);
        addView(q4bVar, eff.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        rm2 rm2Var = new rm2(cn.M(7.0f), cn.M(1.35f), d7c.u0(d7c.h6, z6cVar));
        this.e = rm2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(rm2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        rm2Var.setBounds(0, 0, cn.M(14.0f), cn.M(14.0f));
        addView(imageView, eff.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), false, true, true);
        this.f = kpVar;
        kpVar.setTextColor(d7c.u0(d7c.t6, z6cVar));
        kpVar.b(0.4f, 120L, k93.g);
        kpVar.setTextSize(cn.M(13.0f));
        addView(kpVar, eff.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232220).mutate(), context.getDrawable(2131232221).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        yh1.L.setColor(d7c.u0(d7c.xi, z6cVar));
        yh1.M.setColor(d7c.u0(d7c.P8, z6cVar));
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
            this.L = false;
            this.M = false;
            return;
        }
        this.L = tL_username.active;
        if (j == 0 && tL_username.editable) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.M = z3;
        b(tL_username.username);
        boolean z5 = this.a;
        boolean z6 = this.M;
        kp kpVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743095;
            } else if (this.L) {
                i2 = 2131743096;
            } else {
                i2 = 2131743094;
            }
            kpVar.c(uo6.M0(i2, null), z2, !this.L);
        } else {
            if (z6) {
                i = 2131743099;
            } else if (this.L) {
                i = 2131743100;
            } else {
                i = 2131743098;
            }
            kpVar.c(uo6.M0(i, null), z2, !this.L);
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
            ofFloat.addUpdateListener(new th1(this, (byte) 1));
            this.K.setDuration(120L);
            this.K.setInterpolator(k93.g);
            this.K.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.J = f;
        int i3 = d7c.t6;
        z6c z6cVar = this.b;
        int f3 = mr2.f(this.J, d7c.u0(i3, z6cVar), d7c.u0(d7c.h6, z6cVar));
        this.e.b(f3);
        kpVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.P8));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        q4b q4bVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(uo6.M0(2131743097, null));
            spannableString.setSpan(new dx4(d7c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            q4bVar.l(spannableStringBuilder, false);
            return;
        }
        q4bVar.l("@" + str, false);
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
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f), yh1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f5) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(bs1.z(2, cn.M(35.0f), drawableArr[1]), bs1.y(2, cn.M(29.0f), drawableArr[1]), bs1.w(2, cn.M(35.0f), drawableArr[1]), bs1.j(2, cn.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (f5 > f3) {
            Paint paint = yh1.L;
            int i2 = (int) (f5 * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f) * f5, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(bs1.z(2, cn.M(35.0f), drawableArr[0]), bs1.y(2, cn.M(29.0f), drawableArr[0]), bs1.w(2, cn.M(35.0f), drawableArr[0]), bs1.j(2, cn.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float f6 = this.H.f(false, f4);
        if (f6 > f3) {
            int alpha = d7c.h0.getAlpha();
            d7c.h0.setAlpha((int) (alpha * f6));
            canvas.drawRect(cn.M(70.0f), getHeight() - 1, getWidth(), getHeight(), d7c.h0);
            d7c.h0.setAlpha(alpha);
        }
        if (!this.I) {
            return;
        }
        Paint paint2 = yh1.N;
        paint2.setColor(d7c.v0(null, d7c.Di, false));
        paint2.setAlpha((int) (paint2.getAlpha() * f5));
        RectF rectF = cn.P;
        rectF.set(getWidth() - cn.M(37.0f), cn.M(25.0f), getWidth() - cn.M(21.0f), cn.M(27.0f));
        canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
        rectF.set(getWidth() - cn.M(37.0f), cn.M(31.0f), getWidth() - cn.M(21.0f), cn.M(33.0f));
        canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new th1(this, (byte) 0));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(k93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        rm2 rm2Var;
        kp kpVar;
        z6c z6cVar = this.b;
        try {
            yh1.L.setColor(d7c.u0(d7c.xi, z6cVar));
            yh1.M.setColor(d7c.u0(d7c.P8, z6cVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (rm2Var = this.e) != null && (kpVar = this.f) != null) {
                int f = mr2.f(this.J, d7c.u0(d7c.t6, z6cVar), d7c.u0(d7c.h6, z6cVar));
                rm2Var.b(f);
                kpVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
