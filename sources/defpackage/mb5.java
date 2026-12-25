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
public final class mb5 extends FrameLayout implements qw6, fg4, w6c {
    public static final RectF f0 = new RectF();
    public lb5 H;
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
    public final yi9 b;
    public int b0;
    public yg0 c;
    public float c0;
    public z6c d;
    public TextPaint d0;
    public final Paint e;
    public le0 e0;
    public final jp f;
    public final ep0 h;
    public final ep0 n;
    public final ep0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public mb5(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new ep0(0, this, wp.a, 320L, false);
        k93 k93Var = k93.h;
        this.n = new ep0(1, this, k93Var, 380L, false);
        this.r = new ep0(2, this, k93Var, 380L, false);
        this.c0 = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, eff.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, eff.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        jp jpVar = new jp(false, false, false);
        this.f = jpVar;
        jpVar.x(cn.o());
        jpVar.setCallback(this);
        jpVar.b = 17;
        jpVar.u(-1);
        jpVar.w(cn.M(10.0f));
    }

    public static mb5 c(Context context, z6c z6cVar, lb5 lb5Var, int i) {
        mb5 mb5Var = new mb5(context);
        mb5Var.d = z6cVar;
        mb5Var.H = lb5Var;
        mb5Var.a.setText(uo6.M0(i, null));
        mb5Var.b(false);
        mb5Var.b.setLayoutParams(eff.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        mb5Var.x = d7c.u0(d7c.Ll, z6cVar);
        mb5Var.s = d7c.u0(d7c.Jl, z6cVar);
        mb5Var.w = d7c.u0(d7c.Kl, z6cVar);
        mb5Var.a();
        return mb5Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        ep0 ep0Var = this.h;
        int f = mr2.f(ep0Var.e, i, i2);
        int f2 = mr2.f(ep0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        yg0 yg0Var = this.c;
        if (yg0Var != null && this.Q) {
            yg0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Ll));
        hashSet.add(Integer.valueOf(d7c.Jl));
        hashSet.add(Integer.valueOf(d7c.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb5.b(boolean):void");
    }

    public final float d() {
        float e = k09.e(this.a, this.J);
        return Math.min(cn.M(84.0f), (int) ((cn.V1(cn.O(16.0f), cn.M(8.0f), igf.a((e - cn.M(40.0f)) / cn.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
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
            paint.setColor(d7c.q1(wp.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = igf.a(this.c0, 0.0f, 1.0f) * cn.V1(0.6f, 1.0f, f);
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
            float O = cn.O(1.33f);
            float O2 = cn.O(11.0f) + (f2 / 2.0f);
            float O3 = cn.O(10.0f);
            float O4 = cn.O(16.0f);
            jp jpVar = this.f;
            float max = Math.max(O4, jpVar.c() + cn.M(8.0f));
            float O5 = cn.O(9.333f);
            float O6 = cn.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, d7c.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(2131232787).mutate();
                }
                e19.d().f(0.0f, 0.0f, cn.M(96.0f), cn.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, e19.d().e());
                int O7 = (int) (O2 - cn.O(7.0f));
                int O8 = (int) (O3 - cn.O(7.0f));
                this.P.setBounds(O7, O8, cn.M(14.0f) + O7, cn.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(mr2.f(this.r.e, d7c.v0(null, d7c.Ql, false), d7c.v0(null, d7c.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                jpVar.p(rectF);
                jpVar.draw(canvas);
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
            o = cn.r1("fonts/rextrabold.ttf");
        } else {
            o = cn.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = d7c.u0(d7c.Ll, this.d);
        this.s = d7c.u0(d7c.Jl, this.d);
        this.w = d7c.u0(d7c.Kl, this.d);
        a();
        invalidate();
    }

    public yg0 getBackupImageView() {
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
        yi9 yi9Var = this.b;
        yi9Var.setScaleX(f);
        yi9Var.setScaleY(f);
        yg0 yg0Var = this.c;
        if (yg0Var != null) {
            yg0Var.setScaleX(f);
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

    public void setTabAnimation(lb5 lb5Var) {
        this.H = lb5Var;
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
        float M = cn.M(f);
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
        if (this.x == d7c.u0(d7c.Ll, this.d) && this.s == d7c.u0(d7c.Jl, this.d) && this.w == d7c.u0(d7c.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
