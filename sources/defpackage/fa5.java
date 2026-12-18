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
public final class fa5 extends FrameLayout implements jv6, df4, c6c {
    public static final RectF f0 = new RectF();
    public ea5 H;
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
    public final ei9 b;
    public int b0;
    public xf0 c;
    public float c0;
    public f6c d;
    public TextPaint d0;
    public final Paint e;
    public ld0 e0;
    public final jo f;
    public final fo0 h;
    public final fo0 n;
    public final fo0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public fa5(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fo0(0, this, wo.a, 320L, false);
        i83 i83Var = i83.h;
        this.n = new fo0(1, this, i83Var, 380L, false);
        this.r = new fo0(2, this, i83Var, 380L, false);
        this.c0 = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, zdf.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, zdf.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        jo joVar = new jo(false, false, false);
        this.f = joVar;
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.b = 17;
        joVar.u(-1);
        joVar.w(cm.M(10.0f));
    }

    public static fa5 c(Context context, f6c f6cVar, ea5 ea5Var, int i) {
        fa5 fa5Var = new fa5(context);
        fa5Var.d = f6cVar;
        fa5Var.H = ea5Var;
        fa5Var.a.setText(on6.M0(i, null));
        fa5Var.b(false);
        fa5Var.b.setLayoutParams(zdf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        fa5Var.x = j6c.u0(j6c.Ll, f6cVar);
        fa5Var.s = j6c.u0(j6c.Jl, f6cVar);
        fa5Var.w = j6c.u0(j6c.Kl, f6cVar);
        fa5Var.a();
        return fa5Var;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fo0 fo0Var = this.h;
        int f = lq2.f(fo0Var.e, i, i2);
        int f2 = lq2.f(fo0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        xf0 xf0Var = this.c;
        if (xf0Var != null && this.Q) {
            xf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ll));
        hashSet.add(Integer.valueOf(j6c.Jl));
        hashSet.add(Integer.valueOf(j6c.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa5.b(boolean):void");
    }

    public final float d() {
        float measureText = this.J.measureText(this.a.getText().toString());
        return Math.min(cm.M(84.0f), (int) ((cm.U1(cm.O(16.0f), cm.M(8.0f), dff.a((measureText - cm.M(40.0f)) / cm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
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
            paint.setColor(j6c.p1(wo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = dff.a(this.c0, 0.0f, 1.0f) * cm.U1(0.6f, 1.0f, f);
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
            float O = cm.O(1.33f);
            float O2 = cm.O(11.0f) + (f2 / 2.0f);
            float O3 = cm.O(10.0f);
            float O4 = cm.O(16.0f);
            jo joVar = this.f;
            float max = Math.max(O4, joVar.c() + cm.M(8.0f));
            float O5 = cm.O(9.333f);
            float O6 = cm.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, j6c.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(2131232786).mutate();
                }
                q09.d().f(0.0f, 0.0f, cm.M(96.0f), cm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, q09.d().e());
                int O7 = (int) (O2 - cm.O(7.0f));
                int O8 = (int) (O3 - cm.O(7.0f));
                this.P.setBounds(O7, O8, cm.M(14.0f) + O7, cm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(lq2.f(this.r.e, j6c.v0(null, j6c.Ql, false), j6c.v0(null, j6c.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                joVar.p(rectF);
                joVar.draw(canvas);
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
            o = cm.q1("fonts/rextrabold.ttf");
        } else {
            o = cm.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = j6c.u0(j6c.Ll, this.d);
        this.s = j6c.u0(j6c.Jl, this.d);
        this.w = j6c.u0(j6c.Kl, this.d);
        a();
        invalidate();
    }

    public xf0 getBackupImageView() {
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
        ei9 ei9Var = this.b;
        ei9Var.setScaleX(f);
        ei9Var.setScaleY(f);
        xf0 xf0Var = this.c;
        if (xf0Var != null) {
            xf0Var.setScaleX(f);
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

    public void setTabAnimation(ea5 ea5Var) {
        this.H = ea5Var;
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
        float M = cm.M(f);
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
        if (this.x == j6c.u0(j6c.Ll, this.d) && this.s == j6c.u0(j6c.Jl, this.d) && this.w == j6c.u0(j6c.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void z0(float f, int i) {
    }
}
