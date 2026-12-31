package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class n45 extends FrameLayout implements in6, ka4, tue {
    public static final RectF f0 = new RectF();
    public m45 H;
    public mkb I;
    public final TextPaint J;
    public boolean K;
    public float L;
    public boolean M;
    public float N;
    public boolean O;
    public Drawable P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final TextView a;
    public boolean a0;
    public final d79 b;
    public int b0;
    public wf0 c;
    public float c0;
    public wue d;
    public TextPaint d0;
    public final Paint e;
    public nd0 e0;
    public final wo f;
    public final zn0 h;
    public final zn0 n;
    public final zn0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public n45(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new zn0(0, this, jp.a, 320L, false);
        t43 t43Var = t43.h;
        this.n = new zn0(1, this, t43Var, 380L, false);
        this.r = new zn0(2, this, t43Var, 380L, false);
        this.c0 = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, g2i.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, g2i.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        wo woVar = new wo(false, false, false);
        this.f = woVar;
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.b = 17;
        woVar.u(-1);
        woVar.w(pm.M(10.0f));
    }

    public static n45 c(Context context, wue wueVar, m45 m45Var, int i) {
        n45 n45Var = new n45(context);
        n45Var.d = wueVar;
        n45Var.H = m45Var;
        n45Var.a.setText(rf6.M0(i, null));
        n45Var.b(false);
        n45Var.b.setLayoutParams(g2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n45Var.x = ave.u0(ave.Ll, wueVar);
        n45Var.s = ave.u0(ave.Jl, wueVar);
        n45Var.w = ave.u0(ave.Kl, wueVar);
        n45Var.a();
        return n45Var;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        zn0 zn0Var = this.h;
        int f = en2.f(zn0Var.e, i, i2);
        int f2 = en2.f(zn0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        wf0 wf0Var = this.c;
        if (wf0Var != null && this.Q) {
            wf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Ll));
        hashSet.add(Integer.valueOf(ave.Jl));
        hashSet.add(Integer.valueOf(ave.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.b(boolean):void");
    }

    public final float d() {
        float e = qp8.e(this.a, this.J);
        return Math.min(pm.M(84.0f), (int) ((pm.V1(pm.O(16.0f), pm.M(8.0f), o3i.a((e - pm.M(40.0f)) / pm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        boolean z;
        if (this.K) {
            width = this.L;
        } else {
            width = getWidth();
        }
        float f2 = width;
        if (this.M) {
            f = this.N;
        } else {
            f = this.h.e;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = f0;
        float f3 = 1.0f;
        Paint paint = this.e;
        if (i > 0 && !this.O) {
            paint.setColor(ave.q1(jp.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = o3i.a(this.c0, 0.0f, 1.0f) * pm.V1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        if (!this.y) {
            f3 = this.n.e;
        }
        float f4 = f3 * this.c0;
        int i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, f2, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (i2 > 0) {
            canvas.save();
            float O = pm.O(1.33f);
            float O2 = pm.O(11.0f) + (f2 / 2.0f);
            float O3 = pm.O(10.0f);
            float O4 = pm.O(16.0f);
            wo woVar = this.f;
            float max = Math.max(O4, woVar.c() + pm.M(8.0f));
            float O5 = pm.O(9.333f);
            float O6 = pm.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, ave.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(2131232787).mutate();
                }
                kq8.d().f(0.0f, 0.0f, pm.M(96.0f), pm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, kq8.d().e());
                int O7 = (int) (O2 - pm.O(7.0f));
                int O8 = (int) (O3 - pm.O(7.0f));
                this.P.setBounds(O7, O8, pm.M(14.0f) + O7, pm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(en2.f(this.r.e, ave.v0(null, ave.Ql, false), ave.v0(null, ave.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                woVar.p(rectF);
                woVar.draw(canvas);
            }
            canvas.restore();
        }
        if (z) {
            canvas.restore();
        }
    }

    public final void e(String str, boolean z, boolean z2) {
        this.f.t(str, z2, true);
        this.n.a(!TextUtils.isEmpty(str), z2);
        this.r.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        Typeface o;
        this.h.a(z, z2);
        b(z2);
        if (z) {
            o = pm.r1("fonts/rextrabold.ttf");
        } else {
            o = pm.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = ave.u0(ave.Ll, this.d);
        this.s = ave.u0(ave.Jl, this.d);
        this.w = ave.u0(ave.Kl, this.d);
        a();
        invalidate();
    }

    public wf0 getBackupImageView() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.a0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.b0, 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.K) {
            float measuredWidth = (this.L - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    public void setAdditionalWidth(int i) {
        this.b0 = i;
        this.a0 = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        d79 d79Var = this.b;
        d79Var.setScaleX(f);
        d79Var.setScaleY(f);
        wf0 wf0Var = this.c;
        if (wf0Var != null) {
            wf0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.c0 = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.O != z) {
            this.O = z;
            invalidate();
        }
    }

    public void setTabAnimation(m45 m45Var) {
        this.H = m45Var;
        this.I = null;
        this.S = 0;
        this.T = 0L;
        this.V = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = pm.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.J.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.K = true;
        if (this.L != f) {
            this.L = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        if (this.x == ave.u0(ave.Ll, this.d) && this.s == ave.u0(ave.Jl, this.d) && this.w == ave.u0(ave.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void G0(float f, int i) {
    }
}
