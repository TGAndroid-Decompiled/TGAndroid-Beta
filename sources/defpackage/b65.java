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
public final class b65 extends FrameLayout implements sq6, nb4, h0c {
    public static final RectF c0 = new RectF();
    public a65 E;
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
    public final fd9 b;
    public ad0 b0;
    public mf0 c;
    public k0c d;
    public final Paint e;
    public final io f;
    public final mn0 h;
    public final mn0 n;
    public final mn0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public b65(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new mn0(0, this, vo.a, 320L, false);
        a73 a73Var = a73.h;
        this.n = new mn0(1, this, a73Var, 380L, false);
        this.r = new mn0(2, this, a73Var, 380L, false);
        this.W = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, o6f.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, o6f.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.x(bm.o());
        ioVar.setCallback(this);
        ioVar.b = 17;
        ioVar.u(-1);
        ioVar.w(bm.M(10.0f));
    }

    public static b65 c(Context context, k0c k0cVar, a65 a65Var, int i) {
        b65 b65Var = new b65(context);
        b65Var.d = k0cVar;
        b65Var.E = a65Var;
        b65Var.a.setText(wi6.M0(i, null));
        b65Var.b(false);
        b65Var.b.setLayoutParams(o6f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        b65Var.x = p0c.u0(p0c.Ll, k0cVar);
        b65Var.s = p0c.u0(p0c.Jl, k0cVar);
        b65Var.w = p0c.u0(p0c.Kl, k0cVar);
        b65Var.a();
        return b65Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        mn0 mn0Var = this.h;
        int f = fp2.f(mn0Var.e, i, i2);
        int f2 = fp2.f(mn0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        mf0 mf0Var = this.c;
        if (mf0Var != null && this.N) {
            mf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Ll));
        hashSet.add(Integer.valueOf(p0c.Jl));
        hashSet.add(Integer.valueOf(p0c.Kl));
    }

    public final void b(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b65.b(boolean):void");
    }

    public final float d() {
        float e = vu8.e(this.a, this.G);
        return Math.min(bm.M(84.0f), (int) ((bm.V1(bm.O(16.0f), bm.M(8.0f), u7f.a((e - bm.M(40.0f)) / bm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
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
            paint.setColor(p0c.p1(vo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = u7f.a(this.W, 0.0f, 1.0f) * bm.V1(0.6f, 1.0f, f);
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
            float O = bm.O(1.33f);
            float O2 = bm.O(11.0f) + (f2 / 2.0f);
            float O3 = bm.O(10.0f);
            float O4 = bm.O(16.0f);
            io ioVar = this.f;
            float max = Math.max(O4, ioVar.c() + bm.M(8.0f));
            float O5 = bm.O(9.333f);
            float O6 = bm.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, p0c.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232786).mutate();
                }
                pv8.d().f(0.0f, 0.0f, bm.M(96.0f), bm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, pv8.d().e());
                int O7 = (int) (O2 - bm.O(7.0f));
                int O8 = (int) (O3 - bm.O(7.0f));
                this.M.setBounds(O7, O8, bm.M(14.0f) + O7, bm.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(fp2.f(this.r.e, p0c.v0(null, p0c.Ql, false), p0c.v0(null, p0c.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                ioVar.p(rectF);
                ioVar.draw(canvas);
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
            o = bm.r1("fonts/rextrabold.ttf");
        } else {
            o = bm.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = p0c.u0(p0c.Ll, this.d);
        this.s = p0c.u0(p0c.Jl, this.d);
        this.w = p0c.u0(p0c.Kl, this.d);
        a();
        invalidate();
    }

    public mf0 getBackupImageView() {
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
        fd9 fd9Var = this.b;
        fd9Var.setScaleX(f);
        fd9Var.setScaleY(f);
        mf0 mf0Var = this.c;
        if (mf0Var != null) {
            mf0Var.setScaleX(f);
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

    public void setTabAnimation(a65 a65Var) {
        this.E = a65Var;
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
        float M = bm.M(f);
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
        if (this.x == p0c.u0(p0c.Ll, this.d) && this.s == p0c.u0(p0c.Jl, this.d) && this.w == p0c.u0(p0c.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
