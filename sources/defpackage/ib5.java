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
import org.telegram.tgnet.TLRPC;
public final class ib5 extends FrameLayout implements mw6, ag4, hrd {
    public static final RectF f0 = new RectF();
    public hb5 H;
    public TLRPC.TL_attachMenuBot I;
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
    public final tj9 b;
    public int b0;
    public vg0 c;
    public float c0;
    public krd d;
    public TextPaint d0;
    public final Paint e;
    public je0 e0;
    public final hp f;
    public final bp0 h;
    public final bp0 n;
    public final bp0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ib5(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new bp0(0, this, up.a, 320L, false);
        d93 d93Var = d93.h;
        this.n = new bp0(1, this, d93Var, 380L, false);
        this.r = new bp0(2, this, d93Var, 380L, false);
        this.c0 = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, tzg.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, tzg.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        hp hpVar = new hp(false, false, false);
        this.f = hpVar;
        hpVar.x(an.o());
        hpVar.setCallback(this);
        hpVar.b = 17;
        hpVar.u(-1);
        hpVar.w(an.M(10.0f));
    }

    public static ib5 c(Context context, krd krdVar, hb5 hb5Var, int i) {
        ib5 ib5Var = new ib5(context);
        ib5Var.d = krdVar;
        ib5Var.H = hb5Var;
        ib5Var.a.setText(qo6.M0(i, null));
        ib5Var.b(false);
        ib5Var.b.setLayoutParams(tzg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        ib5Var.x = ord.u0(ord.Ll, krdVar);
        ib5Var.s = ord.u0(ord.Jl, krdVar);
        ib5Var.w = ord.u0(ord.Kl, krdVar);
        ib5Var.a();
        return ib5Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        bp0 bp0Var = this.h;
        int f = gr2.f(bp0Var.e, i, i2);
        int f2 = gr2.f(bp0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        vg0 vg0Var = this.c;
        if (vg0Var != null && this.Q) {
            vg0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Ll));
        hashSet.add(Integer.valueOf(ord.Jl));
        hashSet.add(Integer.valueOf(ord.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib5.b(boolean):void");
    }

    public final float d() {
        float e = g19.e(this.a, this.J);
        return Math.min(an.M(84.0f), (int) ((an.V1(an.O(16.0f), an.M(8.0f), x0h.a((e - an.M(40.0f)) / an.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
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
            paint.setColor(ord.q1(up.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = x0h.a(this.c0, 0.0f, 1.0f) * an.V1(0.6f, 1.0f, f);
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
            float O = an.O(1.33f);
            float O2 = an.O(11.0f) + (f2 / 2.0f);
            float O3 = an.O(10.0f);
            float O4 = an.O(16.0f);
            hp hpVar = this.f;
            float max = Math.max(O4, hpVar.c() + an.M(8.0f));
            float O5 = an.O(9.333f);
            float O6 = an.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, ord.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(2131232787).mutate();
                }
                a29.d().f(0.0f, 0.0f, an.M(96.0f), an.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, a29.d().e());
                int O7 = (int) (O2 - an.O(7.0f));
                int O8 = (int) (O3 - an.O(7.0f));
                this.P.setBounds(O7, O8, an.M(14.0f) + O7, an.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(gr2.f(this.r.e, ord.v0(null, ord.Ql, false), ord.v0(null, ord.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                hpVar.p(rectF);
                hpVar.draw(canvas);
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
            o = an.r1("fonts/rextrabold.ttf");
        } else {
            o = an.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = ord.u0(ord.Ll, this.d);
        this.s = ord.u0(ord.Jl, this.d);
        this.w = ord.u0(ord.Kl, this.d);
        a();
        invalidate();
    }

    public vg0 getBackupImageView() {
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
        tj9 tj9Var = this.b;
        tj9Var.setScaleX(f);
        tj9Var.setScaleY(f);
        vg0 vg0Var = this.c;
        if (vg0Var != null) {
            vg0Var.setScaleX(f);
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

    public void setTabAnimation(hb5 hb5Var) {
        this.H = hb5Var;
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
        float M = an.M(f);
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
        if (this.x == ord.u0(ord.Ll, this.d) && this.s == ord.u0(ord.Jl, this.d) && this.w == ord.u0(ord.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void e0(float f, int i) {
    }
}
