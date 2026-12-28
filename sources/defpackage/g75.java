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
public final class g75 extends FrameLayout implements eq6, kc4, tie {
    public static final RectF f0 = new RectF();
    public f75 H;
    public ppb I;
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
    public final sa9 b;
    public int b0;
    public cg0 c;
    public float c0;
    public wie d;
    public TextPaint d0;
    public final Paint e;
    public sd0 e0;
    public final uo f;
    public final fo0 h;
    public final fo0 n;
    public final fo0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public g75(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fo0(0, this, hp.a, 320L, false);
        h63 h63Var = h63.h;
        this.n = new fo0(1, this, h63Var, 380L, false);
        this.r = new fo0(2, this, h63Var, 380L, false);
        this.c0 = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, nqh.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, nqh.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        uo uoVar = new uo(false, false, false);
        this.f = uoVar;
        uoVar.x(nm.o());
        uoVar.setCallback(this);
        uoVar.b = 17;
        uoVar.u(-1);
        uoVar.w(nm.M(10.0f));
    }

    public static g75 c(Context context, wie wieVar, f75 f75Var, int i) {
        g75 g75Var = new g75(context);
        g75Var.d = wieVar;
        g75Var.H = f75Var;
        g75Var.a.setText(ki6.M0(i, null));
        g75Var.b(false);
        g75Var.b.setLayoutParams(nqh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        g75Var.x = aje.u0(aje.Ll, wieVar);
        g75Var.s = aje.u0(aje.Jl, wieVar);
        g75Var.w = aje.u0(aje.Kl, wieVar);
        g75Var.a();
        return g75Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fo0 fo0Var = this.h;
        int f = ro2.f(fo0Var.e, i, i2);
        int f2 = ro2.f(fo0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        cg0 cg0Var = this.c;
        if (cg0Var != null && this.Q) {
            cg0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Ll));
        hashSet.add(Integer.valueOf(aje.Jl));
        hashSet.add(Integer.valueOf(aje.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g75.b(boolean):void");
    }

    public final float d() {
        float e = vs8.e(this.a, this.J);
        return Math.min(nm.M(84.0f), (int) ((nm.V1(nm.O(16.0f), nm.M(8.0f), trh.a((e - nm.M(40.0f)) / nm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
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
            paint.setColor(aje.q1(hp.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = trh.a(this.c0, 0.0f, 1.0f) * nm.V1(0.6f, 1.0f, f);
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
            float O = nm.O(1.33f);
            float O2 = nm.O(11.0f) + (f2 / 2.0f);
            float O3 = nm.O(10.0f);
            float O4 = nm.O(16.0f);
            uo uoVar = this.f;
            float max = Math.max(O4, uoVar.c() + nm.M(8.0f));
            float O5 = nm.O(9.333f);
            float O6 = nm.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, aje.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(2131232787).mutate();
                }
                pt8.d().f(0.0f, 0.0f, nm.M(96.0f), nm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, pt8.d().e());
                int O7 = (int) (O2 - nm.O(7.0f));
                int O8 = (int) (O3 - nm.O(7.0f));
                this.P.setBounds(O7, O8, nm.M(14.0f) + O7, nm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(ro2.f(this.r.e, aje.v0(null, aje.Ql, false), aje.v0(null, aje.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                uoVar.p(rectF);
                uoVar.draw(canvas);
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
            o = nm.r1("fonts/rextrabold.ttf");
        } else {
            o = nm.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = aje.u0(aje.Ll, this.d);
        this.s = aje.u0(aje.Jl, this.d);
        this.w = aje.u0(aje.Kl, this.d);
        a();
        invalidate();
    }

    public cg0 getBackupImageView() {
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
        sa9 sa9Var = this.b;
        sa9Var.setScaleX(f);
        sa9Var.setScaleY(f);
        cg0 cg0Var = this.c;
        if (cg0Var != null) {
            cg0Var.setScaleX(f);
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

    public void setTabAnimation(f75 f75Var) {
        this.H = f75Var;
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
        float M = nm.M(f);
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
        if (this.x == aje.u0(aje.Ll, this.d) && this.s == aje.u0(aje.Jl, this.d) && this.w == aje.u0(aje.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void a0(float f, int i) {
    }
}
