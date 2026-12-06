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
public final class t35 extends FrameLayout implements xn6, wa4, kvb {
    public static final RectF c0 = new RectF();
    public s35 E;
    public TLRPC.TL_attachMenuBot F;
    public final TextPaint G;
    public boolean H;
    public float I;
    public boolean J;
    public float K;
    public boolean L;
    public Drawable M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public float W;
    public final TextView a;
    public TextPaint a0;
    public final g99 b;
    public uc0 b0;
    public gf0 c;
    public nvb d;
    public final Paint e;
    public final zn f;
    public final in0 h;
    public final in0 n;
    public final in0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public t35(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new in0(0, this, no.a, 320L, false);
        n63 n63Var = n63.h;
        this.n = new in0(1, this, n63Var, 380L, false);
        this.r = new in0(2, this, n63Var, 380L, false);
        this.W = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, n0f.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, n0f.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        zn znVar = new zn(false, false, false);
        this.f = znVar;
        znVar.x(ul.o());
        znVar.setCallback(this);
        znVar.b = 17;
        znVar.u(-1);
        znVar.w(ul.M(10.0f));
    }

    public static t35 c(Context context, nvb nvbVar, s35 s35Var, int i) {
        t35 t35Var = new t35(context);
        t35Var.d = nvbVar;
        t35Var.E = s35Var;
        t35Var.a.setText(fg6.M0(i, null));
        t35Var.b(false);
        t35Var.b.setLayoutParams(n0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        return t35Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        in0 in0Var = this.h;
        int f = qo2.f(in0Var.e, i, i2);
        int f2 = qo2.f(in0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        gf0 gf0Var = this.c;
        if (gf0Var != null && this.N) {
            gf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Rl));
        hashSet.add(Integer.valueOf(svb.Pl));
        hashSet.add(Integer.valueOf(svb.Ql));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.b(boolean):void");
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(ul.M(84.0f), (int) ((ul.T1(ul.O(16.0f), ul.M(8.0f), t1f.a((measureText - ul.M(40.0f)) / ul.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        boolean z;
        if (this.H) {
            width = this.I;
        } else {
            width = getWidth();
        }
        float f2 = width;
        if (this.J) {
            f = this.K;
        } else {
            f = this.h.e;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = c0;
        float f3 = 1.0f;
        Paint paint = this.e;
        if (i > 0 && !this.L) {
            paint.setColor(svb.r1(no.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = t1f.a(this.W, 0.0f, 1.0f) * ul.T1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        if (!this.y) {
            f3 = this.n.e;
        }
        float f4 = f3 * this.W;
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
            float O = ul.O(1.33f);
            float O2 = ul.O(11.0f) + (f2 / 2.0f);
            float O3 = ul.O(10.0f);
            float O4 = ul.O(16.0f);
            zn znVar = this.f;
            float max = Math.max(O4, znVar.c() + ul.M(8.0f));
            float O5 = ul.O(9.333f);
            float O6 = ul.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, svb.Em);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232779).mutate();
                }
                xr8.d().f(0.0f, 0.0f, ul.M(96.0f), ul.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, xr8.d().e());
                int O7 = (int) (O2 - ul.O(7.0f));
                int O8 = (int) (O3 - ul.O(7.0f));
                this.M.setBounds(O7, O8, ul.M(14.0f) + O7, ul.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(qo2.f(this.r.e, svb.x0(null, svb.Wl, false), svb.x0(null, svb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                znVar.p(rectF);
                znVar.draw(canvas);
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
            o = ul.p1("fonts/rextrabold.ttf");
        } else {
            o = ul.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = svb.w0(svb.Rl, this.d);
        this.s = svb.w0(svb.Pl, this.d);
        this.w = svb.w0(svb.Ql, this.d);
        a();
        invalidate();
    }

    public gf0 getBackupImageView() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.U) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.V, 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.H) {
            float measuredWidth = (this.I - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        g99 g99Var = this.b;
        g99Var.setScaleX(f);
        g99Var.setScaleY(f);
        gf0 gf0Var = this.c;
        if (gf0Var != null) {
            gf0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.W = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.L != z) {
            this.L = z;
            invalidate();
        }
    }

    public void setTabAnimation(s35 s35Var) {
        this.E = s35Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.S = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = ul.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.G.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.H = true;
        if (this.I != f) {
            this.I = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        if (this.x == svb.w0(svb.Rl, this.d) && this.s == svb.w0(svb.Pl, this.d) && this.w == svb.w0(svb.Ql, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void J(float f, int i) {
    }
}
