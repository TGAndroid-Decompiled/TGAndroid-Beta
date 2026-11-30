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
public abstract class te1 extends FrameLayout implements hqb {
    public final lm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final lm J;
    public boolean a;
    public final kqb b;
    public final qoa c;
    public final ImageView d;
    public final li2 e;
    public final hn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public te1(Context context, kqb kqbVar) {
        super(context);
        this.a = false;
        this.E = new lm(300L, this, t43.f);
        this.J = new lm(400L, this, t43.h);
        this.b = kqbVar;
        nrb.h(pqb.d6, kqbVar, this);
        qoa qoaVar = new qoa(getContext());
        this.c = qoaVar;
        qoaVar.setTextSize(16);
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setEllipsizeByGradient(true);
        addView(qoaVar, que.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        li2 li2Var = new li2(gl.M(7.0f), gl.M(1.35f), pqb.v0(pqb.n6, kqbVar));
        this.e = li2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(li2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        li2Var.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
        addView(imageView, que.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), false, true, true);
        this.f = hnVar;
        hnVar.setTextColor(pqb.v0(pqb.z6, kqbVar));
        hnVar.b(0.4f, 120L, t43.g);
        hnVar.setTextSize(gl.M(13.0f));
        addView(hnVar, que.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        xe1.I.setColor(pqb.v0(pqb.Fi, kqbVar));
        xe1.J.setColor(pqb.v0(pqb.V8, kqbVar));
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
        hn hnVar = this.f;
        if (z5) {
            if (z6) {
                i2 = 2131743293;
            } else if (this.H) {
                i2 = 2131743294;
            } else {
                i2 = 2131743292;
            }
            hnVar.c(sc6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743297;
            } else if (this.H) {
                i = 2131743298;
            } else {
                i = 2131743296;
            }
            hnVar.c(sc6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new se1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(t43.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = pqb.z6;
        kqb kqbVar = this.b;
        int f3 = en2.f(this.F, pqb.v0(i3, kqbVar), pqb.v0(pqb.n6, kqbVar));
        this.e.b(f3);
        hnVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.V8));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        qoa qoaVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(sc6.M0(2131743295, null));
            spannableString.setSpan(new fp4(pqb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            qoaVar.l(spannableStringBuilder, false);
            return;
        }
        qoaVar.l("@" + str, false);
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
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f), xe1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(dp1.A(2, gl.M(35.0f), drawableArr[1]), dp1.y(2, gl.M(29.0f), drawableArr[1]), dp1.w(2, gl.M(35.0f), drawableArr[1]), dp1.i(2, gl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = xe1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(dp1.A(2, gl.M(35.0f), drawableArr[0]), dp1.y(2, gl.M(29.0f), drawableArr[0]), dp1.w(2, gl.M(35.0f), drawableArr[0]), dp1.i(2, gl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = pqb.j0.getAlpha();
            pqb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(gl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), pqb.j0);
            pqb.j0.setAlpha(alpha);
        }
        Paint paint2 = xe1.K;
        paint2.setColor(pqb.w0(null, pqb.Li, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = gl.P;
        rectF.set(getWidth() - gl.M(37.0f), gl.M(25.0f), getWidth() - gl.M(21.0f), gl.M(27.0f));
        canvas.drawRoundRect(rectF, gl.M(0.3f), gl.M(0.3f), paint2);
        rectF.set(getWidth() - gl.M(37.0f), gl.M(31.0f), getWidth() - gl.M(21.0f), gl.M(33.0f));
        canvas.drawRoundRect(rectF, gl.M(0.3f), gl.M(0.3f), paint2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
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
            ofFloat.addUpdateListener(new se1(this, (byte) 0));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(t43.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        li2 li2Var;
        hn hnVar;
        kqb kqbVar = this.b;
        try {
            xe1.I.setColor(pqb.v0(pqb.Fi, kqbVar));
            xe1.J.setColor(pqb.v0(pqb.V8, kqbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (li2Var = this.e) != null && (hnVar = this.f) != null) {
                int f = en2.f(this.F, pqb.v0(pqb.z6, kqbVar), pqb.v0(pqb.n6, kqbVar));
                li2Var.b(f);
                hnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
