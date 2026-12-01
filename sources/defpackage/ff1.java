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
public abstract class ff1 extends FrameLayout implements vsb {
    public final lm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final lm J;
    public boolean a;
    public final ysb b;
    public final dra c;
    public final ImageView d;
    public final fj2 e;
    public final hn f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public ff1(Context context, ysb ysbVar) {
        super(context);
        this.a = false;
        this.E = new lm(300L, this, q53.f);
        this.J = new lm(400L, this, q53.h);
        this.b = ysbVar;
        aub.h(ctb.d6, ysbVar, this);
        dra draVar = new dra(getContext());
        this.c = draVar;
        draVar.setTextSize(16);
        aub.W(draVar, ctb.G6, ysbVar);
        draVar.setEllipsizeByGradient(true);
        addView(draVar, uxe.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        fj2 fj2Var = new fj2(gl.M(7.0f), gl.M(1.35f), ctb.v0(ctb.n6, ysbVar));
        this.e = fj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(fj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        fj2Var.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
        addView(imageView, uxe.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), false, true, true);
        this.f = hnVar;
        hnVar.setTextColor(ctb.v0(ctb.z6, ysbVar));
        hnVar.b(0.4f, 120L, q53.g);
        hnVar.setTextSize(gl.M(13.0f));
        addView(hnVar, uxe.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(2131232213).mutate(), context.getDrawable(2131232214).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        jf1.I.setColor(ctb.v0(ctb.Fi, ysbVar));
        jf1.J.setColor(ctb.v0(ctb.V8, ysbVar));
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
            hnVar.c(ve6.M0(i2, null), z2, !this.H);
        } else {
            if (z6) {
                i = 2131743297;
            } else if (this.H) {
                i = 2131743298;
            } else {
                i = 2131743296;
            }
            hnVar.c(ve6.M0(i, null), z2, !this.H);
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
            ofFloat.addUpdateListener(new ef1(this, (byte) 1));
            this.G.setDuration(120L);
            this.G.setInterpolator(q53.g);
            this.G.start();
            return;
        }
        if (z4) {
            f = 1.0f;
        }
        this.F = f;
        int i3 = ctb.z6;
        ysb ysbVar = this.b;
        int f3 = yn2.f(this.F, ctb.v0(i3, ysbVar), ctb.v0(ctb.n6, ysbVar));
        this.e.b(f3);
        hnVar.setTextColor(f3);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
        hashSet.add(Integer.valueOf(ctb.V8));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        dra draVar = this.c;
        if (isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(ve6.M0(2131743295, null));
            spannableString.setSpan(new hq4(ctb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            draVar.l(spannableStringBuilder, false);
            return;
        }
        draVar.l("@" + str, false);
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
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f), jf1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f2 = 255.0f;
            drawableArr[1].setBounds(pp1.A(2, gl.M(35.0f), drawableArr[1]), pp1.y(2, gl.M(29.0f), drawableArr[1]), pp1.w(2, gl.M(35.0f), drawableArr[1]), pp1.i(2, gl.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f2 = 255.0f;
            f3 = 0.0f;
        }
        if (e > f3) {
            Paint paint = jf1.I;
            int i2 = (int) (e * f2);
            paint.setAlpha(i2);
            canvas.drawCircle(gl.M(35.0f), gl.M(29.0f), gl.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i2);
            drawableArr[0].setBounds(pp1.A(2, gl.M(35.0f), drawableArr[0]), pp1.y(2, gl.M(29.0f), drawableArr[0]), pp1.w(2, gl.M(35.0f), drawableArr[0]), pp1.i(2, gl.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        if (this.x) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        float e2 = this.E.e(false, f4);
        if (e2 > f3) {
            int alpha = ctb.j0.getAlpha();
            ctb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(gl.M(70.0f), getHeight() - 1, getWidth(), getHeight(), ctb.j0);
            ctb.j0.setAlpha(alpha);
        }
        Paint paint2 = jf1.K;
        paint2.setColor(ctb.w0(null, ctb.Li, false));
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
            ofFloat.addUpdateListener(new ef1(this, (byte) 0));
            this.s.addListener(new y7((byte) 12, this, z));
            this.s.setInterpolator(q53.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override
    public final void updateColors() {
        fj2 fj2Var;
        hn hnVar;
        ysb ysbVar = this.b;
        try {
            jf1.I.setColor(ctb.v0(ctb.Fi, ysbVar));
            jf1.J.setColor(ctb.v0(ctb.V8, ysbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (fj2Var = this.e) != null && (hnVar = this.f) != null) {
                int f = yn2.f(this.F, ctb.v0(ctb.z6, ysbVar), ctb.v0(ctb.n6, ysbVar));
                fj2Var.b(f);
                hnVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
