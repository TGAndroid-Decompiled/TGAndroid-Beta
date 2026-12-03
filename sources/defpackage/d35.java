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
public final class d35 extends FrameLayout implements fn6, sa4, otb {
    public static final RectF c0 = new RectF();
    public c35 E;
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
    public final n79 b;
    public oc0 b0;
    public af0 c;
    public rtb d;
    public final Paint e;
    public final tn f;
    public final cn0 h;
    public final cn0 n;
    public final cn0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public d35(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new cn0(0, this, ho.a, 320L, false);
        j63 j63Var = j63.h;
        this.n = new cn0(1, this, j63Var, 380L, false);
        this.r = new cn0(2, this, j63Var, 380L, false);
        this.W = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, sye.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, sye.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        tn tnVar = new tn(false, false, false);
        this.f = tnVar;
        tnVar.x(ol.o());
        tnVar.setCallback(this);
        tnVar.b = 17;
        tnVar.u(-1);
        tnVar.w(ol.M(10.0f));
    }

    public static d35 c(Context context, rtb rtbVar, c35 c35Var, int i) {
        d35 d35Var = new d35(context);
        d35Var.d = rtbVar;
        d35Var.E = c35Var;
        d35Var.a.setText(of6.M0(i, null));
        d35Var.b(false);
        d35Var.b.setLayoutParams(sye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        return d35Var;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        cn0 cn0Var = this.h;
        int f = lo2.f(cn0Var.e, i, i2);
        int f2 = lo2.f(cn0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        af0 af0Var = this.c;
        if (af0Var != null && this.N) {
            af0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Tl));
        hashSet.add(Integer.valueOf(wtb.Rl));
        hashSet.add(Integer.valueOf(wtb.Sl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.b(boolean):void");
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(ol.M(84.0f), (int) ((ol.S1(ol.O(16.0f), ol.M(8.0f), yze.a((measureText - ol.M(40.0f)) / ol.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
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
            paint.setColor(wtb.p1(ho.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = yze.a(this.W, 0.0f, 1.0f) * ol.S1(0.6f, 1.0f, f);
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
            float O = ol.O(1.33f);
            float O2 = ol.O(11.0f) + (f2 / 2.0f);
            float O3 = ol.O(10.0f);
            float O4 = ol.O(16.0f);
            tn tnVar = this.f;
            float max = Math.max(O4, tnVar.c() + ol.M(8.0f));
            float O5 = ol.O(9.333f);
            float O6 = ol.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, wtb.Gm);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232775).mutate();
                }
                gq8.d().f(0.0f, 0.0f, ol.M(96.0f), ol.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, gq8.d().e());
                int O7 = (int) (O2 - ol.O(7.0f));
                int O8 = (int) (O3 - ol.O(7.0f));
                this.M.setBounds(O7, O8, ol.M(14.0f) + O7, ol.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(lo2.f(this.r.e, wtb.w0(null, wtb.Yl, false), wtb.w0(null, wtb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                tnVar.p(rectF);
                tnVar.draw(canvas);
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
            o = ol.o1("fonts/rextrabold.ttf");
        } else {
            o = ol.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = wtb.v0(wtb.Tl, this.d);
        this.s = wtb.v0(wtb.Rl, this.d);
        this.w = wtb.v0(wtb.Sl, this.d);
        a();
        invalidate();
    }

    public af0 getBackupImageView() {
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

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        n79 n79Var = this.b;
        n79Var.setScaleX(f);
        n79Var.setScaleY(f);
        af0 af0Var = this.c;
        if (af0Var != null) {
            af0Var.setScaleX(f);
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

    public void setTabAnimation(c35 c35Var) {
        this.E = c35Var;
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
        float M = ol.M(f);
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
        if (this.x == wtb.v0(wtb.Tl, this.d) && this.s == wtb.v0(wtb.Rl, this.d) && this.w == wtb.v0(wtb.Sl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void G(float f, int i) {
    }
}
